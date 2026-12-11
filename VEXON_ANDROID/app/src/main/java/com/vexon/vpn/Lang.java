package com.vexon.vpn;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** Minimal bilingual (Arabic/English) string table for the app's own UI chrome.
 *  Not Android resource-based on purpose: the whole UI is built in Java, so a simple
 *  runtime lookup keeps things simple. Defaults to the device language on first run,
 *  then remembers whatever the user picks in Settings. */
public final class Lang {
    public static String cur = "ar";
    private static final Map<String, String> AR = new HashMap<>();
    private static final Map<String, String> EN = new HashMap<>();

    private static void put(String k, String ar, String en) { AR.put(k, ar); EN.put(k, en); }

    static {
        put("app_tag", "اتصال آمن وسريع", "Fast & secure connection");
        put("disconnected", "غير متصل", "Disconnected");
        put("connecting", "جارٍ الاتصال…", "Connecting…");
        put("connected", "متصل", "Connected");
        put("failed", "فشل الاتصال", "Connection failed");
        put("download", "تحميل", "Download");
        put("upload", "رفع", "Upload");
        put("snap", "سناب", "Snapchat");
        put("youtube", "يوتيوب", "YouTube");
        put("none_cat", "دون عرض", "No category");
        put("custom", "مخصص", "Custom");
        put("tab_home", "الرئيسية", "Home");
        put("tab_speed", "السرعة", "Speed");
        put("tab_logs", "السجلات", "Logs");
        put("tab_settings", "الإعدادات", "Settings");
        put("settings_title", "الإعدادات", "Settings");
        put("choose_language", "اختر لغة", "Choose language");
        put("notifications", "الإشعارات", "Notifications");
        put("notif_desc", "تُحذف الإشعارات تلقائياً كل 24 ساعة", "Notifications are cleared automatically every 24 hours");
        put("speed_test", "اختبار السرعة", "Speed test");
        put("security_privacy", "الأمان والخصوصية", "Security & privacy");
        put("security_body",
            "جميع الإعدادات المخزّنة على جهازك مشفّرة بمفتاح خاص بجهازك (Android Keystore) ولا يمكن استخراجها كنص عادي. الإعدادات القادمة من الخادم أو ملفات .vxn الخارجية محمية ولا يمكن نسخها من داخل التطبيق.",
            "All configs stored on your device are encrypted with a device-bound key (Android Keystore) and can't be extracted as plain text. Configs from the server or external .vxn files are sealed and can't be copied from inside the app.");
        put("about_app", "حول التطبيق", "About app");
        put("contact_dev", "تواصل مع المطوّر", "Contact developer");
        put("appearance", "المظهر", "Appearance");
        put("dark_mode", "داكن", "Dark");
        put("light_mode", "فاتح", "Light");
        put("custom_configs", "الإعدادات", "Configs");
        put("no_configs", "لا توجد إعدادات بعد", "No configs yet");
        put("select_to_connect", "اختر إعداداً للاتصال", "Select a config to connect");
        put("version", "الإصدار", "Version");
        put("ok", "حسناً", "OK");
        put("cancel", "إلغاء", "Cancel");
        put("delete", "حذف", "Delete");
        put("back", "رجوع", "Back");
        put("managed_hint", "هذا القسم يُدار تلقائياً من الخادم — يمكنك اختياره أو حذفه فقط", "This category is server-managed — select or delete only");
        put("run_test", "بدء الفحص", "Run test");
        put("no_server_configs", "لا توجد إعدادات بعد لهذا القسم. انتظر ملفاً من البوت أو زامن مع الخادم.", "No configs yet for this category. Wait for a file from the bot, or sync with the server.");
    }

    public static String t(String k) {
        Map<String, String> m = "ar".equals(cur) ? AR : EN;
        String v = m.get(k);
        return v == null ? k : v;
    }

    public static boolean rtl() { return "ar".equals(cur); }

    public static void init(Context c) {
        SharedPreferences sp = c.getSharedPreferences("vexon_lang", 0);
        String saved = sp.getString("lang", null);
        if (saved != null) { cur = saved; return; }
        cur = "ar".equals(Locale.getDefault().getLanguage()) ? "ar" : "en";
    }

    public static void set(Context c, String lang) {
        cur = lang;
        c.getSharedPreferences("vexon_lang", 0).edit().putString("lang", lang).apply();
    }

    private Lang() {}
}
