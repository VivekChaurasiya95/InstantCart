package androidx.compose.material;

import android.text.Html;
import android.widget.TextView;
import com.google.mlkit.genai.common.GenAiException;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5647a;
    public final /* synthetic */ String b;

    public /* synthetic */ i1(String str, int i2) {
        this.f5647a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        in.swiggy.android.cappingsdk.data.entity.a aVar;
        int i2 = this.f5647a;
        boolean z = false;
        int i3 = 5;
        String str = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                androidx.compose.ui.semantics.y.h(b0Var, str);
                androidx.compose.ui.semantics.y.l(b0Var, 5);
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                androidx.compose.ui.semantics.y.h(b0Var2, str);
                androidx.compose.ui.semantics.y.l(b0Var2, 5);
                return Unit.f87273a;
            case 2:
                Pair pair = (Pair) obj;
                pair.getClass();
                return Boolean.valueOf(Intrinsics.e(pair.f87263a, str));
            case 3:
                return Boolean.valueOf(Intrinsics.e((String) obj, str));
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(Intrinsics.e((String) ((com.moengage.core.internal.model.t) entry.getValue()).f24465e.getF87262a(), str));
            case 5:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, str);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.y.h(b0Var4, str);
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                androidx.compose.ui.semantics.y.h(b0Var5, str);
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.semantics.b0 b0Var6 = (androidx.compose.ui.semantics.b0) obj;
                b0Var6.getClass();
                androidx.compose.ui.semantics.y.h(b0Var6, str);
                return Unit.f87273a;
            case 9:
                androidx.compose.ui.semantics.b0 b0Var7 = (androidx.compose.ui.semantics.b0) obj;
                b0Var7.getClass();
                androidx.compose.ui.semantics.y.h(b0Var7, str);
                return Unit.f87273a;
            case 10:
                androidx.compose.ui.semantics.b0 b0Var8 = (androidx.compose.ui.semantics.b0) obj;
                b0Var8.getClass();
                androidx.compose.ui.semantics.y.h(b0Var8, str);
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.semantics.b0 b0Var9 = (androidx.compose.ui.semantics.b0) obj;
                b0Var9.getClass();
                androidx.compose.ui.semantics.y.h(b0Var9, str);
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.semantics.b0 b0Var10 = (androidx.compose.ui.semantics.b0) obj;
                b0Var10.getClass();
                androidx.compose.ui.semantics.y.h(b0Var10, str);
                return Unit.f87273a;
            case 13:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU1 = aVar2.u1("SELECT * FROM capped_data WHERE widgetId = ?");
                try {
                    if (str == null) {
                        cVarU1.i(1);
                    } else {
                        cVarU1.y(1, str);
                    }
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "widgetId");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "entityType");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "journeyId");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "currentCount");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "cappingMode");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "isRealtime");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "timestamp");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "isSynced");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "isDiscarded");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "anyData");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "extraCol1");
                    int iS12 = com.facebook.appevents.internal.e.s(cVarU1, "extraCol2");
                    int iS13 = com.facebook.appevents.internal.e.s(cVarU1, "extraCol3");
                    if (cVarU1.s1()) {
                        aVar = new in.swiggy.android.cappingsdk.data.entity.a(cVarU1.R0(iS), cVarU1.R0(iS2), cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3), (int) cVarU1.getLong(iS4), cVarU1.R0(iS5), ((int) cVarU1.getLong(iS6)) != 0, cVarU1.getLong(iS7), ((int) cVarU1.getLong(iS8)) != 0, ((int) cVarU1.getLong(iS9)) != 0, cVarU1.isNull(iS10) ? null : cVarU1.R0(iS10), cVarU1.isNull(iS11) ? null : cVarU1.R0(iS11), cVarU1.isNull(iS12) ? null : cVarU1.R0(iS12), cVarU1.isNull(iS13) ? null : cVarU1.R0(iS13));
                    } else {
                        aVar = null;
                    }
                    cVarU1.close();
                    return aVar;
                } catch (Throwable th) {
                    cVarU1.close();
                    throw th;
                }
            case 14:
                androidx.compose.ui.semantics.b0 b0Var11 = (androidx.compose.ui.semantics.b0) obj;
                b0Var11.getClass();
                if (str != null) {
                    kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
                    b0Var11.a(androidx.compose.ui.semantics.w.M, str);
                }
                return Unit.f87273a;
            case 15:
                androidx.compose.ui.semantics.b0 b0Var12 = (androidx.compose.ui.semantics.b0) obj;
                b0Var12.getClass();
                androidx.compose.ui.semantics.y.h(b0Var12, str);
                return Unit.f87273a;
            case 16:
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                androidx.compose.foundation.lazy.l.m(lVar, null, new androidx.compose.runtime.internal.f(new v3(str, i3), true, 1695356998), 3);
                return Unit.f87273a;
            case 17:
                androidx.compose.ui.semantics.b0 b0Var13 = (androidx.compose.ui.semantics.b0) obj;
                b0Var13.getClass();
                androidx.compose.ui.semantics.y.h(b0Var13, str);
                return Unit.f87273a;
            case 18:
                androidx.compose.ui.semantics.b0 b0Var14 = (androidx.compose.ui.semantics.b0) obj;
                b0Var14.getClass();
                androidx.compose.ui.semantics.y.h(b0Var14, str);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.ui.semantics.b0 b0Var15 = (androidx.compose.ui.semantics.b0) obj;
                b0Var15.getClass();
                androidx.compose.ui.semantics.y.h(b0Var15, str);
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.semantics.b0 b0Var16 = (androidx.compose.ui.semantics.b0) obj;
                b0Var16.getClass();
                androidx.compose.ui.semantics.y.h(b0Var16, str);
                return Unit.f87273a;
            case 21:
                TextView textView = (TextView) obj;
                textView.getClass();
                textView.setText(Html.fromHtml(str, 63));
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.semantics.b0 b0Var17 = (androidx.compose.ui.semantics.b0) obj;
                b0Var17.getClass();
                androidx.compose.ui.semantics.y.h(b0Var17, str);
                return Unit.f87273a;
            case 23:
                androidx.compose.ui.semantics.b0 b0Var18 = (androidx.compose.ui.semantics.b0) obj;
                b0Var18.getClass();
                androidx.compose.ui.semantics.y.h(b0Var18, str);
                return Unit.f87273a;
            case 24:
                androidx.compose.ui.semantics.b0 b0Var19 = (androidx.compose.ui.semantics.b0) obj;
                b0Var19.getClass();
                androidx.compose.ui.semantics.y.h(b0Var19, str);
                return Unit.f87273a;
            case 25:
                androidx.compose.ui.semantics.b0 b0Var20 = (androidx.compose.ui.semantics.b0) obj;
                b0Var20.getClass();
                androidx.compose.ui.semantics.y.h(b0Var20, str);
                return Unit.f87273a;
            case 26:
                androidx.compose.ui.semantics.b0 b0Var21 = (androidx.compose.ui.semantics.b0) obj;
                b0Var21.getClass();
                androidx.compose.ui.semantics.y.h(b0Var21, str);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.ui.semantics.b0 b0Var22 = (androidx.compose.ui.semantics.b0) obj;
                b0Var22.getClass();
                androidx.compose.ui.semantics.y.h(b0Var22, str);
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.semantics.b0 b0Var23 = (androidx.compose.ui.semantics.b0) obj;
                b0Var23.getClass();
                androidx.compose.ui.semantics.y.h(b0Var23, str);
                return Unit.f87273a;
            default:
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                aVar3.getClass();
                if ((aVar3 instanceof in.swiggy.android.feature.filters.viewmodel.a) && StringsKt.K(((in.swiggy.android.feature.filters.viewmodel.a) aVar3).v, str, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
