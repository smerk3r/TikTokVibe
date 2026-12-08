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
import android.content.SharedPreferences;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(246, 239, 255);
    private static final int PANEL = Color.WHITE;
    private static final int ACCENT = Color.rgb(137, 82, 222);
    private static final int TEXT = Color.rgb(45, 28, 67);
    private static final int MUTED = Color.rgb(119, 101, 139);
    private LinearLayout root, body;
    private boolean vibeFeed = false;
    private boolean liked = false;
    private int likes = 128;
    private long openedAt;
    private SharedPreferences prefs;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("tiktokvibe_local", MODE_PRIVATE);
        liked = prefs.getBoolean("liked", false);
        likes = prefs.getInt("likes", 128);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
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
        b.setTextSize(13);
        b.setBackground(shape(ACCENT, 24));
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void base(String subtitle) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 14, 16, 6);
        root.setBackgroundColor(BG);
        TextView brand = label("Vibe", 28, TEXT, true);
        root.addView(brand);
        root.addView(label(subtitle, 13, MUTED, false));
        body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(0, 14, 0, 8);
        root.addView(body, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        addNavigation();
    }

    private void addNavigation() {
        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(0, 5, 0, 4);
        nav.setBackground(shape(Color.WHITE, 22));
        String[] names = {"⌂\nГлавная", "⌕\nПоиск", "+", "♡\nВходящие", "◉\nПрофиль"};
        Runnable[] actions = {
            this::showHome,
            () -> simplePage("Поиск", "Поиск пока работает как локальный макет."),
            () -> Toast.makeText(this, "Публикация видео появится в следующем обновлении.", Toast.LENGTH_SHORT).show(),
            () -> simplePage("Входящие", "Локальный прототип чатов. Сообщения между устройствами пока не синхронизируются."),
            () -> simplePage("Профиль", "Твой профиль Vibe\n\nАккаунт пока хранится только на этом устройстве.")
        };
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            TextView item = label(names[i], 11, i == 2 ? ACCENT : TEXT, true);
            item.setGravity(Gravity.CENTER);
            nav.addView(item, new LinearLayout.LayoutParams(0, 52, 1));
            item.setOnClickListener(v -> actions[index].run());
        }
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, 56);
        np.topMargin = 6;
        root.addView(nav, np);
    }

    private void showHome() {
        base("Короткие видео");
        LinearLayout switcher = new LinearLayout(this);
        switcher.setOrientation(LinearLayout.HORIZONTAL);
        Button classic = button("Для вас", () -> { vibeFeed = false; showHome(); });
        Button vibe = button("Vibe Feed", () -> { vibeFeed = true; showHome(); });
        switcher.addView(classic, new LinearLayout.LayoutParams(0, 46, 1));
        switcher.addView(vibe, new LinearLayout.LayoutParams(0, 46, 1));
        body.addView(switcher);

        LinearLayout video = new LinearLayout(this);
        video.setOrientation(LinearLayout.VERTICAL);
        video.setGravity(Gravity.CENTER);
        video.setPadding(20, 20, 20, 20);
        GradientDrawable videoBg = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(220, 196, 255), Color.rgb(184, 145, 245), Color.rgb(238, 216, 255)});
        videoBg.setCornerRadius(26);
        video.setBackground(videoBg);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1, 0, 1);
        vp.setMargins(0, 12, 0, 10);
        body.addView(video, vp);

        TextView play = label("▶", 58, Color.WHITE, true);
        play.setGravity(Gravity.CENTER);
        video.addView(play);
        TextView hint = label(vibeFeed ? "Добро пожаловать в Vibe Feed" : "Твоя лента видео", 19, TEXT, true);
        hint.setGravity(Gravity.CENTER);
        video.addView(hint);
        TextView note = label("Здесь будет воспроизведение коротких видео", 13, TEXT, false);
        note.setGravity(Gravity.CENTER);
        video.addView(note);

        body.addView(label("@vibecreator   ✓ DevVibe", 15, TEXT, true));
        body.addView(label("Демо-публикация • только на этом устройстве", 11, MUTED, false));
        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        Button like = button((liked ? "♥ " : "♡ ") + likes, () -> {
            liked = !liked;
            likes += liked ? 1 : -1;
            prefs.edit().putBoolean("liked", liked).putInt("likes", likes).apply();
            showHome();
        });
        Button comments = button("Комментарии", () ->
            Toast.makeText(this, "Комментарии добавим в следующей версии.", Toast.LENGTH_SHORT).show());
        actions.addView(like, new LinearLayout.LayoutParams(0, 46, 1));
        actions.addView(comments, new LinearLayout.LayoutParams(0, 46, 1));
        body.addView(actions);
    }

    private void simplePage(String title, String message) {
        base(title);
        TextView text = label(message, 16, TEXT, false);
        text.setGravity(Gravity.CENTER);
        body.addView(text, new LinearLayout.LayoutParams(-1, 0, 1));
    }
}
