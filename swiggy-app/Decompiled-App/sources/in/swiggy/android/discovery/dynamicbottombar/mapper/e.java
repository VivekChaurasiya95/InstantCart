package in.swiggy.android.discovery.dynamicbottombar.mapper;

import android.os.Bundle;
import in.swiggy.android.mndutils.interfaces.t;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41819a;

    public /* synthetic */ e(int i2) {
        this.f41819a = i2;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final boolean a(String str) {
        switch (this.f41819a) {
            case 0:
                return StringsKt.K(str, "swiggy://home", false);
            default:
                return com.facebook.appevents.cloudbridge.c.C(str);
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Bundle b(String str) {
        switch (this.f41819a) {
            case 0:
                return null;
            default:
                Bundle bundle = new Bundle();
                bundle.putString("deeplink", str);
                bundle.putBoolean("activity_controlled_bottom_bar", true);
                return bundle;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.mapper.interfaces.a
    public final Function0 c(String str, t tVar) {
        switch (this.f41819a) {
            case 0:
                return new d(tVar, str, 0);
            default:
                return new d(tVar, str, 2);
        }
    }
}
