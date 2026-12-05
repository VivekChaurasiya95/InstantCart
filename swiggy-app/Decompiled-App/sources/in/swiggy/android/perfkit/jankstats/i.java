package in.swiggy.android.perfkit.jankstats;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.text.Text;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.pnrscan_kit.k;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.b0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61876a;

    public /* synthetic */ i(int i2) {
        this.f61876a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.f61876a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if ((value instanceof Boolean) || (value instanceof Number)) {
                    return new Pair(str, value);
                }
                if (value instanceof String) {
                    return new Pair(str, b0.I(40, (String) value));
                }
                return null;
            case 1:
                Pair pair = (Pair) obj;
                pair.getClass();
                return Boolean.valueOf(j.b.contains((String) pair.f87263a));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Boolean.valueOf(in.swiggy.android.perfkit.logging.b.f61915a.f((String) entry2.getKey()));
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                entry3.getClass();
                String str2 = (String) entry3.getKey();
                Object value2 = entry3.getValue();
                if ((value2 instanceof Boolean) || (value2 instanceof Number)) {
                    return new Pair(str2, value2);
                }
                if (value2 instanceof String) {
                    return new Pair(str2, b0.I(100, (String) value2));
                }
                return null;
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                return entry4.getKey() + "=" + entry4.getValue();
            case 5:
                Map.Entry entry5 = (Map.Entry) obj;
                return entry5.getKey() + "=" + entry5.getValue();
            case 6:
                Map.Entry entry6 = (Map.Entry) obj;
                entry6.getClass();
                return entry6.getKey() + "=" + entry6.getValue();
            case 7:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                PerformanceLevel performanceLevel = (PerformanceLevel) pair2.f87263a;
                float fFloatValue = ((Number) pair2.b).floatValue();
                return performanceLevel.name() + "×" + fFloatValue;
            case 8:
                Pair pair3 = (Pair) obj;
                pair3.getClass();
                in.swiggy.android.perfkit.perfprofiling.constants.a aVar = PerformanceClass.Companion;
                int iIntValue = ((Number) pair3.f87263a).intValue();
                aVar.getClass();
                String strA = in.swiggy.android.perfkit.perfprofiling.constants.a.a(iIntValue);
                Object obj2 = pair3.b;
                return l.o(strA, ((Number) obj2).floatValue() == 1.0f ? "" : l.m(obj2, "(WEIGHT: ", ")"));
            case 9:
                Map.Entry entry7 = (Map.Entry) obj;
                entry7.getClass();
                if (((in.swiggy.android.perfkit.recyclerview.d) entry7.getKey()).a() > 0 && ((in.swiggy.android.perfkit.recyclerview.e) entry7.getValue()).b() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                Map.Entry entry8 = (Map.Entry) obj;
                entry8.getClass();
                if (((in.swiggy.android.perfkit.recyclerview.d) entry8.getKey()).a() > 0 && ((in.swiggy.android.perfkit.recyclerview.e) entry8.getValue()).a() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                String text = ((Text.Line) obj).getText();
                text.getClass();
                return text;
            case 12:
                k kVar = (k) obj;
                kVar.getClass();
                return kVar.f62241g;
            case 13:
                k kVar2 = (k) obj;
                kVar2.getClass();
                return kVar2.f62240f;
            case 14:
                k kVar3 = (k) obj;
                kVar3.getClass();
                return kVar3.f62237c;
            case 15:
                k kVar4 = (k) obj;
                kVar4.getClass();
                return kVar4.f62237c;
            case 16:
                k kVar5 = (k) obj;
                kVar5.getClass();
                return kVar5.b;
            case 17:
                k kVar6 = (k) obj;
                kVar6.getClass();
                return kVar6.f62237c;
            case 18:
                k kVar7 = (k) obj;
                kVar7.getClass();
                return kVar7.b;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                k kVar8 = (k) obj;
                kVar8.getClass();
                return kVar8.f62239e;
            case 20:
                k kVar9 = (k) obj;
                kVar9.getClass();
                return kVar9.f62241g;
            case 21:
                k kVar10 = (k) obj;
                kVar10.getClass();
                return kVar10.f62240f;
            case 22:
                k kVar11 = (k) obj;
                kVar11.getClass();
                return kVar11.f62237c;
            case 23:
                k kVar12 = (k) obj;
                kVar12.getClass();
                return kVar12.f62240f;
            case 24:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                RatingRoute ratingRoute = (RatingRoute) obj;
                ratingRoute.getClass();
                return ratingRoute.f34558e;
            case 26:
                RatingRoute ratingRoute2 = (RatingRoute) obj;
                ratingRoute2.getClass();
                return h2.a(ratingRoute2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Unit.f87273a;
            case 28:
                return Unit.f87273a;
            default:
                defpackage.b0 b0Var = (defpackage.b0) obj;
                b0Var.getClass();
                b0Var.c();
                return Unit.f87273a;
        }
    }
}
