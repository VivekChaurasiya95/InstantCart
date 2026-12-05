package in.swiggy.android.referral;

import android.graphics.BlurMaskFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62587a;

    public /* synthetic */ c(int i2) {
        this.f62587a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j2;
        switch (this.f62587a) {
            case 0:
                ((List) obj).getClass();
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commons.utils.w.l("HorizontalllDishItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.commons.utils.w.l("FavoriteUseCaseHelper", (Throwable) obj);
                return Unit.f87273a;
            case 3:
                in.swiggy.android.commons.utils.w.l("FavoriteUseCaseHelper", (Throwable) obj);
                return Unit.f87273a;
            case 4:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT COALESCE(SUM(fileSizeBytes), 0) FROM screenshot_queue");
                try {
                    if (cVarU1.s1()) {
                        j2 = cVarU1.getLong(0);
                        break;
                    } else {
                        j2 = 0;
                    }
                    return Long.valueOf(j2);
                } finally {
                    cVarU1.close();
                }
            case 5:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("SELECT COUNT(*) FROM screenshot_queue");
                try {
                    return Integer.valueOf(cVarU2.s1() ? (int) cVarU2.getLong(0) : 0);
                } finally {
                    cVarU2.close();
                }
            case 6:
                androidx.sqlite.a aVar3 = (androidx.sqlite.a) obj;
                aVar3.getClass();
                androidx.sqlite.c cVarU3 = aVar3.u1("SELECT COUNT(*) FROM screenshot_queue WHERE state = ?");
                try {
                    cVarU3.y(1, "PENDING");
                    return Integer.valueOf(cVarU3.s1() ? (int) cVarU3.getLong(0) : 0);
                } finally {
                    cVarU3.close();
                }
            case 7:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                h0Var.a();
                float fV0 = h0Var.v0(2.5f);
                float fV1 = h0Var.v0(1.0f);
                float fV2 = h0Var.v0(12.0f);
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                LinearGradient linearGradient = new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (bVar.h() >> 32)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new int[]{-14397208, -2671129, -1093069}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                Paint.Style style = Paint.Style.STROKE;
                paint.setStyle(style);
                Paint.Cap cap = Paint.Cap.ROUND;
                paint.setStrokeCap(cap);
                paint.setStrokeWidth(fV0);
                paint.setAlpha(110);
                paint.setMaskFilter(new BlurMaskFilter(h0Var.v0(8.0f), BlurMaskFilter.Blur.NORMAL));
                paint.setShader(linearGradient);
                Paint paint2 = new Paint(1);
                paint2.setStyle(style);
                paint2.setStrokeCap(cap);
                paint2.setStrokeWidth(fV1);
                paint2.setShader(linearGradient);
                float fMax = Math.max(fV0, fV1) / 2.0f;
                float f2 = fV2 - fMax;
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = 0.0f;
                }
                androidx.compose.ui.graphics.y yVarK = bVar.b.k();
                RectF rectF = new RectF(fMax, fMax, Float.intBitsToFloat((int) (bVar.h() >> 32)) - fMax, Float.intBitsToFloat((int) (bVar.h() & 4294967295L)) - fMax);
                androidx.compose.ui.graphics.d.a(yVarK).drawRoundRect(rectF, f2, f2, paint);
                ((androidx.compose.ui.graphics.c) yVarK).f7024a.drawRoundRect(rectF, f2, f2, paint2);
                return Unit.f87273a;
            case 8:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 10:
                ((androidx.compose.foundation.text.contextmenu.data.b) obj).getClass();
                return Boolean.FALSE;
            case 11:
                TabEntity tabEntity = (TabEntity) obj;
                tabEntity.getClass();
                return tabEntity.getData().getId();
            case 12:
                in.swiggy.android.commons.utils.w.l("SearchQueryViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 13:
                ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 14:
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                return Unit.f87273a;
            case 18:
                in.swiggy.android.commons.utils.w.i("SearchSuggestionsViewModel", "Collection dish search error", (Throwable) obj);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
                iVar.getClass();
                String strS = iVar.f58703a.a().S();
                return strS != null ? strS : "";
            case 20:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar2 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
                iVar2.getClass();
                String strH = iVar2.f58703a.a().H();
                return strH == null ? "" : strH;
            case 21:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar3 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
                iVar3.getClass();
                String strH2 = iVar3.f58703a.a().H();
                return strH2 == null ? "" : strH2;
            case 22:
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar4 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
                iVar4.getClass();
                String strH3 = iVar4.f58703a.a().H();
                return strH3 == null ? "" : strH3;
            case 23:
                in.swiggy.android.splashcommon.models.d dVar = (in.swiggy.android.splashcommon.models.d) obj;
                dVar.getClass();
                return defpackage.w.m(dVar.f64525a, CLConstants.SALT_DELIMETER, dVar.b);
            case 24:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                gVar.f88615c = true;
                return Unit.f87273a;
            case 25:
                return Unit.f87273a;
            case 26:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.f87263a + "=" + pair.b;
            case 28:
                kotlinx.serialization.json.g gVar3 = (kotlinx.serialization.json.g) obj;
                gVar3.getClass();
                gVar3.f88615c = true;
                return Unit.f87273a;
            default:
                CartUpdateParams cartUpdateParams = (CartUpdateParams) obj;
                cartUpdateParams.getClass();
                String str = cartUpdateParams.f65106a;
                if (str != null) {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str != null) {
                        return str;
                    }
                }
                return "EmptyRxId";
        }
    }
}
