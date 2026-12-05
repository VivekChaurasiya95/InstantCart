package in.swiggy.android.utils.appupdates;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.ForceUpdateSettings$Companion$getEmptySettings$type$1;
import in.swiggy.android.apputils.g;
import in.swiggy.android.commoninterfaces.d;
import java.util.ArrayList;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67991a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f67992c;

    public b(SharedPreferences sharedPreferences, d dVar, int i2) {
        this.f67991a = i2;
        switch (i2) {
            case 1:
                sharedPreferences.getClass();
                dVar.getClass();
                this.b = sharedPreferences;
                this.f67992c = dVar;
                break;
            case 2:
                sharedPreferences.getClass();
                dVar.getClass();
                this.b = sharedPreferences;
                this.f67992c = dVar;
                break;
            default:
                sharedPreferences.getClass();
                dVar.getClass();
                this.b = sharedPreferences;
                this.f67992c = dVar;
                break;
        }
    }

    public final void a() {
        switch (this.f67991a) {
            case 0:
                this.f67992c.getClass();
                break;
            case 1:
                this.f67992c.getClass();
                break;
            default:
                this.f67992c.getClass();
                break;
        }
    }

    public final String b() {
        int i2 = this.f67991a;
        SharedPreferences sharedPreferences = this.b;
        switch (i2) {
            case 0:
                new ForceUpdateSettings$Companion$getEmptySettings$type$1().getType();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new g("", "", "", ""));
                String strD = m.t().d(arrayList);
                strD.getClass();
                return sharedPreferences.getString("v2_android_consumer_force_version_update_instamart", strD);
            case 1:
                new ForceUpdateSettings$Companion$getEmptySettings$type$1().getType();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new g("", "", "", ""));
                String strD2 = m.t().d(arrayList2);
                strD2.getClass();
                return sharedPreferences.getString("v2_android_consumer_force_version_update", strD2);
            default:
                return sharedPreferences.getString("v2_android_consumer_force_version_update_toing", "");
        }
    }

    public final boolean c() {
        int i2;
        a();
        int i3 = this.f67991a;
        SharedPreferences sharedPreferences = this.b;
        switch (i3) {
            case 0:
                try {
                    String string = sharedPreferences.getString("v2_android_consumer_optional_update_for_instamart", "1104");
                    i2 = string != null ? Integer.parseInt(string) : Integer.parseInt("1104");
                } catch (Exception unused) {
                    i2 = Integer.parseInt("1104");
                }
                break;
            case 1:
                try {
                    String string2 = sharedPreferences.getString("v2_android_consumer_optional_update", "1104");
                    i2 = string2 != null ? Integer.parseInt(string2) : Integer.parseInt("1104");
                } catch (Exception unused2) {
                    i2 = Integer.parseInt("1104");
                }
                break;
            default:
                try {
                    String string3 = sharedPreferences.getString("v2_android_consumer_optional_update_for_toing", "1");
                    i2 = string3 != null ? Integer.parseInt(string3) : Integer.parseInt("1");
                } catch (Exception unused3) {
                    i2 = Integer.parseInt("1");
                }
                break;
        }
        return 1895 < i2;
    }

    public final boolean d() {
        int i2;
        a();
        int i3 = this.f67991a;
        SharedPreferences sharedPreferences = this.b;
        switch (i3) {
            case 0:
                try {
                    String string = sharedPreferences.getString("v2_android_consumer_force_update_instamart", "1104");
                    i2 = string != null ? Integer.parseInt(string) : Integer.parseInt("1104");
                } catch (Exception unused) {
                    i2 = Integer.parseInt("1104");
                }
                break;
            case 1:
                try {
                    String string2 = sharedPreferences.getString("v2_android_consumer_force_update", "1104");
                    i2 = string2 != null ? Integer.parseInt(string2) : Integer.parseInt("1104");
                } catch (Exception unused2) {
                    i2 = Integer.parseInt("1104");
                }
                break;
            default:
                try {
                    String string3 = sharedPreferences.getString("v2_android_consumer_force_update_toing", "1");
                    i2 = string3 != null ? Integer.parseInt(string3) : Integer.parseInt("1");
                } catch (Exception unused3) {
                    i2 = Integer.parseInt("1");
                }
                break;
        }
        return 1895 < i2;
    }
}
