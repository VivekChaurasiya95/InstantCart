package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends o0 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(boolean z, int i2) {
        super(z);
        this.r = i2;
    }

    @Override // androidx.navigation.o0
    public final Object a(Bundle bundle, String str) {
        switch (this.r) {
            case 0:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                boolean z = bundle.getBoolean(str, false);
                if (z || !bundle.getBoolean(str, true)) {
                    return Boolean.valueOf(z);
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 1:
                bundle.getClass();
                str.getClass();
                float f2 = bundle.getFloat(str, Float.MIN_VALUE);
                if (f2 != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f2);
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 2:
                bundle.getClass();
                str.getClass();
                return Integer.valueOf(com.google.android.play.core.appupdate.b.d0(bundle, str));
            case 3:
                bundle.getClass();
                str.getClass();
                long j2 = bundle.getLong(str, Long.MIN_VALUE);
                if (j2 != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
                    return Long.valueOf(j2);
                }
                androidx.camera.core.impl.utils.p.L(str);
                throw null;
            case 4:
                bundle.getClass();
                str.getClass();
                return Integer.valueOf(com.google.android.play.core.appupdate.b.d0(bundle, str));
            default:
                bundle.getClass();
                str.getClass();
                if (!com.google.android.play.core.appupdate.b.N(bundle, str) || com.google.android.play.core.appupdate.b.w0(bundle, str)) {
                    return null;
                }
                return com.google.android.play.core.appupdate.b.m0(bundle, str);
        }
    }

    @Override // androidx.navigation.o0
    public final String b() {
        switch (this.r) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            case 4:
                return "reference";
            default:
                return "string";
        }
    }

    @Override // androidx.navigation.o0
    public final Object d(String str) {
        boolean z = true;
        switch (this.r) {
            case 0:
                str.getClass();
                if (!Intrinsics.e(str, "true")) {
                    if (!Intrinsics.e(str, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                        com.google.gson.internal.c.t("A boolean NavType only accepts \"true\" or \"false\" values.");
                        return null;
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                str.getClass();
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                str.getClass();
                return Integer.valueOf(kotlin.text.x.x(str, "0x", false) ? Integer.parseInt(str.substring(2), CharsKt.checkRadix(16)) : Integer.parseInt(str));
            case 3:
                str.getClass();
                String strF = kotlin.text.x.p(str, "L", false) ? defpackage.w.f(1, 0, str) : str;
                return Long.valueOf(kotlin.text.x.x(str, "0x", false) ? Long.parseLong(strF.substring(2), CharsKt.checkRadix(16)) : Long.parseLong(strF));
            case 4:
                str.getClass();
                return Integer.valueOf(kotlin.text.x.x(str, "0x", false) ? Integer.parseInt(str.substring(2), CharsKt.checkRadix(16)) : Integer.parseInt(str));
            default:
                str.getClass();
                if (Intrinsics.e(str, "null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // androidx.navigation.o0
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                str.getClass();
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                str.getClass();
                bundle.putFloat(str, fFloatValue);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue);
                break;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                str.getClass();
                bundle.putLong(str, jLongValue);
                break;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue2);
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                if (str2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putString(str, str2);
                }
                break;
        }
    }

    @Override // androidx.navigation.o0
    public String f(Object obj) {
        switch (this.r) {
            case 5:
                String str = (String) obj;
                if (str == null) {
                    return "null";
                }
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.f(obj);
        }
    }
}
