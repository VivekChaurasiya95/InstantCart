package in.swiggy.android.commonsui.alternatecachekeys.transformers;

import android.content.Context;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.manager.q;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.f0;
import java.net.URL;
import kotlin.Pair;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32098a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f32100d = q.d();

    public f(Context context, String str, boolean z) {
        this.f32098a = context;
        this.b = str;
        this.f32099c = z;
    }

    public static int b(String str, String str2) {
        try {
            int iR = StringsKt.R(str, str2, 0, false, 6);
            if (iR != -1) {
                int iR2 = StringsKt.R(str, ",", iR, false, 4);
                int iR3 = StringsKt.R(str, RemoteSettings.FORWARD_SLASH_STRING, iR, false, 4);
                if (iR2 != -1 || iR3 != -1) {
                    return iR2 != -1 ? Integer.parseInt(str.substring(iR + str2.length(), iR2)) : Integer.parseInt(str.substring(iR + str2.length(), iR3));
                }
            }
            return 0;
        } catch (Exception e2) {
            FirebaseCrashlytics.getInstance().recordException(e2);
            return 0;
        }
    }

    @Override // in.swiggy.android.commons.utils.f0
    public final com.bumptech.glide.load.d a(m mVar) {
        String strT;
        String strReplace;
        m mVar2;
        Context context = this.f32098a;
        q qVar = this.f32100d;
        mVar.getClass();
        try {
            String strC = mVar.c();
            strC.getClass();
            String strSubstring = "";
            try {
                int iR = StringsKt.R(strC, "upload/", 0, false, 6);
                if (iR != -1) {
                    int i2 = iR + 7;
                    int iR2 = StringsKt.R(strC, RemoteSettings.FORWARD_SLASH_STRING, i2, false, 4);
                    strSubstring = (iR2 != -1 && StringsKt.K(strC.substring(i2, iR2), ",", false)) ? strC.substring(iR2 + 1) : strC.substring(i2);
                }
            } catch (Exception e2) {
                FirebaseCrashlytics.getInstance().recordException(e2);
            }
            if (StringsKt.T(strSubstring)) {
                return mVar;
            }
            String strC2 = mVar.c();
            if (mVar.f15353f == null) {
                mVar.f15353f = new URL(mVar.d());
            }
            String host = mVar.f15353f.getHost();
            host.getClass();
            String str = this.b;
            if (host.equals(str)) {
                strT = strC2;
            } else {
                strC2.getClass();
                strT = x.t(strC2, host, str, false);
            }
            if (this.f32099c) {
                strT.getClass();
                strReplace = new Regex("f_webp").replace(strT, "f_avif");
            } else {
                strT.getClass();
                strReplace = new Regex("f_avif").replace(strT, "f_webp");
            }
            if (qVar.c(context) == ConnectionQuality.GOOD || qVar.c(context) == ConnectionQuality.EXCELLENT || !in.swiggy.android.commons.utils.imageutil.b.a().containsKey(strSubstring)) {
                mVar2 = new m(strReplace.toString());
            } else {
                strC2.getClass();
                int iB = b(strC2, "w_");
                int iB2 = b(strC2, "h_");
                if (iB == 0 || iB2 == 0) {
                    mVar2 = new m(strReplace.toString());
                } else {
                    Pair pair = (Pair) in.swiggy.android.commons.utils.imageutil.b.a().get(strSubstring);
                    int iIntValue = pair != null ? ((Number) pair.f87263a).intValue() : 0;
                    Pair pair2 = (Pair) in.swiggy.android.commons.utils.imageutil.b.a().get(strSubstring);
                    int iIntValue2 = pair2 != null ? ((Number) pair2.b).intValue() : 0;
                    if (iIntValue == 0 || iIntValue2 == 0) {
                        mVar2 = new m(strReplace.toString());
                    } else {
                        int iC = c(iIntValue, qVar);
                        int iC2 = c(iIntValue2, qVar);
                        String strReplace2 = new Regex("h_" + iB2).replace(strReplace, "h_" + iC2);
                        strReplace = new Regex("w_" + iB).replace(strReplace2, "w_" + iC);
                        mVar2 = new m(strReplace.toString());
                    }
                }
            }
            return mVar2;
        } catch (Exception e3) {
            FirebaseCrashlytics.getInstance().recordException(e3);
            return mVar;
        }
    }

    public abstract int c(int i2, q qVar);
}
