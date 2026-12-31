package ir.fontmaker.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends Activity {

    // پالت
    private static final int BG_DARK = 0xFF0A0C10;
    private static final int CARD_BG = 0xFF11151C;
    private static final int CARD_STROKE = 0xFF222834;
    private static final int ACCENT = 0xFFD4AF37;
    private static final int TEXT_PRIMARY = 0xFFF5F7FB;
    private static final int TEXT_MUTED = 0xFF8A94A6;
    private static final int TEXT_DISABLED = 0xFF5A6478;
    private static final int GREEN = 0xFF10B981;
    private static final int COPY_BG = 0xFF1E2A28;

    // ویجت‌ها
    private EditText inputText;
    private CheckBox decorativeCheck;
    private LinearLayout resultsContainer;
    private TextView countLabel;
    private Button buildButton;

    private final Handler handler = new Handler(Looper.getMainLooper());

    // نگاشت‌های یونیکد
    private Map<Character, String> boldMap;
    private Map<Character, String> italicMap;
    private Map<Character, String> boldItalicMap;
    private Map<Character, String> boldSansMap;
    private Map<Character, String> italicSansMap;
    private Map<Character, String> boldItalicSansMap;
    private Map<Character, String> scriptBoldMap;
    private Map<Character, String> frakturMap;
    private Map<Character, String> frakturBoldMap;
    private Map<Character, String> doubleStruckMap;
    private Map<Character, String> monospaceMap;
    private Map<Character, String> smallCapsMap;

    // تزئینات
    private final String[][] decorations = {
            {"✰", "✰"}, {"✦", "✦"}, {"★", "★"}, {"✧", "✧"},
            {"☆", "☆"}, {"✩", "✩"}, {"✪", "✪"}, {"✫", "✫"},
            {"✬", "✬"}, {"✭", "✭"}, {"✮", "✮"}, {"✯", "✯"},
            {"꧁", "꧂"}, {"༺", "༻"}, {"⚡", "⚡"}, {"🔥", "🔥"},
            {"💎", "💎"}, {"👑", "👑"}, {"💘", "💘"}, {"🌿", "🌿"},
            {"✨", "✨"}, {"🍃", "🍃"}, {"🌸", "🌸"}, {"〽️", "〽️"},
            {"💋", "💋"}, {"🖤", "🖤"}, {"🤍", "🤍"}, {"❤️", "❤️"},
            {"🧡", "🧡"}, {"💛", "💛"}, {"💚", "💚"}, {"💙", "💙"},
            {"💜", "💜"}, {"🤎", "🤎"}, {"❣️", "❣️"}, {"💕", "💕"},
            {"💞", "💞"}, {"💓", "💓"}, {"💗", "💗"}, {"💖", "💖"},
            {"💝", "💝"}, {"💟", "💟"}, {"☮️", "☮️"}, {"☯️", "☯️"},
            {"🔱", "🔱"}, {"🏆", "🏆"}, {"🥇", "🥇"}, {"🎯", "🎯"},
            {"🚀", "🚀"}, {"⭐", "⭐"}, {"🌟", "🌟"}, {"💫", "💫"},
            {"❄️", "❄️"}, {"🌊", "🌊"}, {"🌈", "🌈"}, {"☀️", "☀️"},
            {"🌙", "🌙"}, {"☁️", "☁️"}, {"⛅", "⛅"}, {"🌧️", "🌧️"},
            {"⛈️", "⛈️"}, {"🌨️", "🌨️"}, {"☃️", "☃️"}, {"⛄", "⛄"},
            {"💨", "💨"}, {"💧", "💧"}, {"💦", "💦"}, {"☔", "☔"},
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildMaps();

        try {
            getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        } catch (Exception e) {}
        try {
            if (android.os.Build.VERSION.SDK_INT >= 21) {
                getWindow().setStatusBarColor(BG_DARK);
            }
        } catch (Exception e) {}

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG_DARK);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));

        TextView title = text("فونت‌ساز", 26, ACCENT, Typeface.create(Typeface.SERIF, Typeface.BOLD));
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = text("متن انگلیسی خود را بنویسید تا ۱۰۰+ فونت ساخته شود", 13, TEXT_MUTED);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        subLp.topMargin = dp(4);
        subtitle.setLayoutParams(subLp);
        root.addView(subtitle);

        inputText = new EditText(this);
        inputText.setHint("متن خود را بنویسید...");
        inputText.setHintTextColor(TEXT_DISABLED);
        inputText.setTextColor(TEXT_PRIMARY);
        inputText.setTextSize(16);
        inputText.setTypeface(Typeface.MONOSPACE);
        inputText.setBackground(box(CARD_BG, 14, CARD_STROKE, 1));
        inputText.setPadding(dp(14), dp(14), dp(14), dp(14));
        inputText.setSingleLine(true);
        inputText.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams inLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        inLp.topMargin = dp(16);
        inputText.setLayoutParams(inLp);
        root.addView(inputText);

        decorativeCheck = new CheckBox(this);
        decorativeCheck.setText("فونت‌های تزئینی هم بساز (۸۰+ استایل)");
        decorativeCheck.setTextColor(TEXT_PRIMARY);
        decorativeCheck.setTextSize(14);
        decorativeCheck.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        decorativeCheck.setChecked(true);
        try {
            decorativeCheck.setButtonTintList(ColorStateList.valueOf(ACCENT));
        } catch (Exception e) {}
        LinearLayout.LayoutParams ckLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ckLp.topMargin = dp(10);
        decorativeCheck.setLayoutParams(ckLp);
        root.addView(decorativeCheck);

        buildButton = new Button(this);
        buildButton.setText("✨ ساخت فونت‌ها ✨");
        buildButton.setTextColor(0xFF0A0C10);
        buildButton.setTextSize(16);
        buildButton.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        buildButton.setBackground(box(ACCENT, 14, 0, 0));
        buildButton.setAllCaps(false);
        LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(56));
        btnLp.topMargin = dp(12);
        buildButton.setLayoutParams(btnLp);
        buildButton.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { buildFonts(); }
        });
        root.addView(buildButton);

        countLabel = text("", 13, GREEN);
        countLabel.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams clLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clLp.topMargin = dp(10);
        countLabel.setLayoutParams(clLp);
        root.addView(countLabel);

        ScrollView resultsScroll = new ScrollView(this);
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        slp.topMargin = dp(8);
        resultsScroll.setLayoutParams(slp);

        resultsContainer = new LinearLayout(this);
        resultsContainer.setOrientation(LinearLayout.VERTICAL);
        resultsContainer.setLayoutParams(new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        resultsScroll.addView(resultsContainer);
        root.addView(resultsScroll);

        setContentView(root);
    }

    // ===== Helpers =====

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    private GradientDrawable box(int color, int radiusDp, int strokeColor, int strokeDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        if (strokeDp > 0) g.setStroke(dp(strokeDp), strokeColor);
        return g;
    }

    private TextView text(String s, int sizeSp, int color, Typeface tf) {
        TextView tv = new TextView(this);
        tv.setText(s);
        tv.setTextSize(sizeSp);
        tv.setTextColor(color);
        if (tf != null) tv.setTypeface(tf);
        return tv;
    }

    // ===== Maps =====

    private void buildMaps() {
        boldMap = new HashMap<>();
        addRange(boldMap, 0x1D400, 26, 'A');
        addRange(boldMap, 0x1D41A, 26, 'a');
        addRange(boldMap, 0x1D7CE, 10, '0');

        italicMap = new HashMap<>();
        addRange(italicMap, 0x1D434, 26, 'A');
        addRange(italicMap, 0x1D44E, 26, 'a');
        addRange(italicMap, 0x1D7CE, 10, '0');

        boldItalicMap = new HashMap<>();
        addRange(boldItalicMap, 0x1D468, 26, 'A');
        addRange(boldItalicMap, 0x1D482, 26, 'a');

        boldSansMap = new HashMap<>();
        addRange(boldSansMap, 0x1D5D4, 26, 'A');
        addRange(boldSansMap, 0x1D5EE, 26, 'a');

        italicSansMap = new HashMap<>();
        addRange(italicSansMap, 0x1D608, 26, 'A');
        addRange(italicSansMap, 0x1D622, 26, 'a');

        boldItalicSansMap = new HashMap<>();
        addRange(boldItalicSansMap, 0x1D63C, 26, 'A');
        addRange(boldItalicSansMap, 0x1D656, 26, 'a');

        scriptBoldMap = new HashMap<>();
        addRange(scriptBoldMap, 0x1D4D0, 26, 'A');
        addRange(scriptBoldMap, 0x1D4EA, 26, 'a');

        frakturMap = new HashMap<>();
        addRange(frakturMap, 0x1D504, 26, 'A');
        addRange(frakturMap, 0x1D51E, 26, 'a');

        frakturBoldMap = new HashMap<>();
        addRange(frakturBoldMap, 0x1D56C, 26, 'A');
        addRange(frakturBoldMap, 0x1D586, 26, 'a');

        doubleStruckMap = new HashMap<>();
        addRange(doubleStruckMap, 0x1D538, 26, 'A');
        addRange(doubleStruckMap, 0x1D552, 26, 'a');
        addRange(doubleStruckMap, 0x1D7D8, 10, '0');

        monospaceMap = new HashMap<>();
        addRange(monospaceMap, 0x1D670, 26, 'A');
        addRange(monospaceMap, 0x1D68A, 26, 'a');
        addRange(monospaceMap, 0x1D7F6, 10, '0');

        smallCapsMap = new HashMap<>();
        putSmallCaps(smallCapsMap);
    }

    private void addRange(Map<Character, String> map, int start, int count, char base) {
        for (int i = 0; i < count; i++) {
            map.put((char)(base + i), new String(Character.toChars(start + i)));
        }
    }

    private void putSmallCaps(Map<Character, String> map) {
        char[] a = {'ᴀ','ʙ','ᴄ','ᴅ','ᴇ','ꜰ','ɢ','ʜ','ɪ','ᴊ','ᴋ','ʟ','ᴍ','ɴ','ᴏ','ᴘ','ǫ','ʀ','ꜱ','ᴛ','ᴜ','ᴠ','ᴡ','x','ʏ','ᴢ'};
        for (int i = 0; i < 26; i++) {
            map.put((char)('a' + i), String.valueOf(a[i]));
            map.put((char)('A' + i), String.valueOf(a[i]));
        }
    }

    private String convert(String text, Map<Character, String> map) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            String mapped = map.get(c);
            if (mapped != null) sb.append(mapped);
            else sb.append(c);
        }
        return sb.toString();
    }

    // ===== Build =====

    private void buildFonts() {
        final String raw = inputText.getText().toString().trim();
        if (raw.isEmpty()) {
            Toast.makeText(this, "اول یه متن بنویس!", Toast.LENGTH_SHORT).show();
            return;
        }

        final boolean includeDecorative = decorativeCheck.isChecked();
        resultsContainer.removeAllViews();
        countLabel.setText("در حال ساخت...");

        new Thread(new Runnable() {
            @Override public void run() {
                final List<String> results = new ArrayList<>();

                // ۱۵ فونت اصلی
                results.add(convert(raw, boldMap));
                results.add(convert(raw, italicMap));
                results.add(convert(raw, boldItalicMap));
                results.add(convert(raw, boldSansMap));
                results.add(convert(raw, italicSansMap));
                results.add(convert(raw, boldItalicSansMap));
                results.add(convert(raw, scriptBoldMap));
                results.add(convert(raw, frakturMap));
                results.add(convert(raw, frakturBoldMap));
                results.add(convert(raw, doubleStruckMap));
                results.add(convert(raw, monospaceMap));
                results.add(convert(raw, smallCapsMap));

                // تزئینی
                if (includeDecorative) {
                    String[] bases = {
                            convert(raw, boldMap),
                            convert(raw, italicMap),
                            convert(raw, scriptBoldMap),
                            convert(raw, frakturMap),
                            convert(raw, doubleStruckMap),
                            convert(raw, monospaceMap),
                            convert(raw, smallCapsMap),
                    };
                    for (String[] dec : decorations) {
                        String prefix = dec[0];
                        String suffix = dec[1];
                        for (String b : bases) {
                            results.add(prefix + " " + b + " " + suffix);
                        }
                    }
                }

                handler.post(new Runnable() {
                    @Override public void run() {
                        renderResults(results);
                    }
                });
            }
        }).start();
    }

    private void renderResults(List<String> results) {
        resultsContainer.removeAllViews();
        countLabel.setText("✅ " + PersianDigits.toFa(results.size()) + " فونت ساخته شد");

        for (int i = 0; i < results.size(); i++) {
            final String styledText = results.get(i);

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setBackground(box(CARD_BG, 12, CARD_STROKE, 1));
            row.setPadding(dp(12), dp(10), dp(12), dp(10));
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rlp.bottomMargin = dp(6);
            row.setLayoutParams(rlp);

            TextView num = text("[ " + PersianDigits.toFa(i + 1) + " ] -", 13, ACCENT,
                    Typeface.MONOSPACE);
            LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            nlp.rightMargin = dp(8);
            num.setLayoutParams(nlp);
            row.addView(num);

            TextView styled = text(styledText, 18, TEXT_PRIMARY, null);
            styled.setLayoutParams(new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            row.addView(styled);

            Button copyBtn = new Button(this);
            copyBtn.setText("📋 کپی");
            copyBtn.setTextColor(TEXT_PRIMARY);
            copyBtn.setTextSize(12);
            copyBtn.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            copyBtn.setAllCaps(false);
            copyBtn.setBackground(box(COPY_BG, 10, ACCENT, 1));
            copyBtn.setPadding(dp(10), dp(6), dp(10), dp(6));
            LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            clp.leftMargin = dp(8);
            copyBtn.setLayoutParams(clp);
            copyBtn.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    copyToClipboard(styledText);
                    Toast.makeText(MainActivity.this, "کپی شد ✅", Toast.LENGTH_SHORT).show();
                }
            });
            row.addView(copyBtn);

            resultsContainer.addView(row);
        }
    }

    private void copyToClipboard(String s) {
        try {
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText("font", s));
        } catch (Exception e) {}
    }
}