package androidx.room;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11913a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11914c;

    public v(String str, boolean z) {
        this.f11913a = 2;
        this.f11914c = str;
        this.b = z;
    }

    public void a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f11914c);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.b);
        editorEdit.apply();
    }

    public String toString() {
        switch (this.f11913a) {
            case 2:
                String str = this.b ? "Applink" : "Unclassified";
                String str2 = this.f11914c;
                if (str2 == null) {
                    return str;
                }
                return str + '(' + str2 + ')';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v(boolean z, String str, int i2) {
        this.f11913a = i2;
        this.b = z;
        this.f11914c = str;
    }
}
