package dev.vibe.tiktokvibe;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(10, 10, 14);
    private final int panel = Color.rgb(24, 24, 31);
    private final int accent = Color.rgb(177, 92, 255);
    private LinearLayout root, body;
    private boolean vibeFeed = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackground(shape(accent, 24));
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void base(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 12, 18, 8);
        root.setBackgroundColor(bg);
        TextView brand = label("TikTokVibe", 25, Color.WHITE, true);
        root.addView(brand);
        TextView heading = label(title, 14, Color.LTGRAY, false);
        root.addView(heading);
        body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(0, 16, 0, 8);
        root.addView(body, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        addNavigation();
    }

    private void addNavigation() {
        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(0, 8, 0, 4);
        String[] names = {"Главная", "Поиск", "+", "Входящие", "Профиль"};
        Runnable[] actions = {
            this::showHome,
            () -> simplePage("Поиск", "Поиск пользователей и видео появится после подключения сервера."),
            () -> Toast.makeText(this, "Публикация станет доступна после настройки загрузки видео.", Toast.LENGTH_SHORT).show(),
            () -> simplePage("Входящие", "Здесь будут чаты и уведомления."),
            () -> simplePage("Профиль", "Профиль, подписки, публикации и значки Vibe.")
        };
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            TextView item = label(names[i], 12, i == 2 ? accent : Color.WHITE, true);
            item.setGravity(Gravity.CENTER);
            nav.addView(item, new LinearLayout.LayoutParams(0, 48, 1));
            item.setOnClickListener(v -> actions[index].run());
        }
        root.addView(nav);
    }

    private void showHome() {
        base("Короткие видео • Для вас");
        LinearLayout switcher = new LinearLayout(this);
        switcher.setOrientation(LinearLayout.HORIZONTAL);
        Button classic = button("TikTok Feed", () -> { vibeFeed = false; showHome(); });
        Button vibe = button("Vibe Feed", () -> { vibeFeed = true; showHome(); });
        switcher.addView(classic, new LinearLayout.LayoutParams(0, 48, 1));
        switcher.addView(vibe, new LinearLayout.LayoutParams(0, 48, 1));
        body.addView(switcher);

        LinearLayout video = new LinearLayout(this);
        video.setOrientation(LinearLayout.VERTICAL);
        video.setGravity(Gravity.CENTER);
        video.setPadding(20, 20, 20, 20);
        video.setBackground(shape(panel, 22));
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1, 0, 1);
        vp.setMargins(0, 14, 0, 10);
        body.addView(video, vp);

        TextView play = label("▶", 54, Color.WHITE, true);
        play.setGravity(Gravity.CENTER);
        video.addView(play);
        TextView hint = label(vibeFeed ? "Добро пожаловать в Vibe Feed" : "Твоя лента видео", 19, Color.WHITE, true);
        hint.setGravity(Gravity.CENTER);
        video.addView(hint);
        TextView note = label("Здесь появятся видео после подключения Firebase и загрузки контента.", 13, Color.LTGRAY, false);
        note.setGravity(Gravity.CENTER);
        video.addView(note);

        TextView creator = label("@tiktokvibe  ✓ DevVibe", 15, Color.WHITE, true);
        body.addView(creator);
        TextView time = label("Публикации будут показывать точное время: «несколько секунд назад».", 12, Color.LTGRAY, false);
        body.addView(time);
        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.addView(button("♡ Лайк", () -> Toast.makeText(this, "Лайки подключим через Firebase.", Toast.LENGTH_SHORT).show()), new LinearLayout.LayoutParams(0, 48, 1));
        actions.addView(button("Комментарии", () -> Toast.makeText(this, "Комментарии подключим через Firebase.", Toast.LENGTH_SHORT).show()), new LinearLayout.LayoutParams(0, 48, 1));
        body.addView(actions);
    }

    private void simplePage(String title, String message) {
        base(title);
        TextView text = label(message, 16, Color.WHITE, false);
        text.setGravity(Gravity.CENTER);
        body.addView(text, new LinearLayout.LayoutParams(-1, 0, 1));
    }
}
