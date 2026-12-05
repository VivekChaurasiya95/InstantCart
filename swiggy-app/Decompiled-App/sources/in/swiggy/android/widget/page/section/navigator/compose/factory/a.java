package in.swiggy.android.widget.page.section.navigator.compose.factory;

import android.content.Context;
import android.graphics.DashPathEffect;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.f;
import in.swiggy.android.widget.presearchquery.compose.p;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76032a;

    public /* synthetic */ a(int i2) {
        this.f76032a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f76032a) {
            case 0:
                Tab tab = (Tab) obj;
                tab.getClass();
                return tab.getTitle();
            case 1:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.f(1);
                return Unit.f87273a;
            case 2:
                p pVar = (p) obj;
                pVar.getClass();
                return pVar.f76229a;
            case 3:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.presearchquery.compose.factory.a aVar = (in.swiggy.android.widget.presearchquery.compose.factory.a) obj;
                aVar.getClass();
                return aVar.f76176a.f76224c;
            case 5:
                in.swiggy.android.widget.primary.filters.compose.kit.b bVar = (in.swiggy.android.widget.primary.filters.compose.kit.b) obj;
                bVar.getClass();
                return bVar.f76356a;
            case 6:
                return Unit.f87273a;
            case 7:
                return Unit.f87273a;
            case 8:
                return Unit.f87273a;
            case 9:
                d dVar = (d) obj;
                dVar.getClass();
                float fV0 = dVar.v0(1.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f;
                dVar.w(in.swiggy.android.widget.rating.item.compose.a.f76568a, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : fV0, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new m(new DashPathEffect(new float[]{dVar.v0(2.0f), dVar.v0(2.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case 10:
                return Unit.f87273a;
            case 11:
                return Unit.f87273a;
            case 12:
                ((Integer) obj).intValue();
                return Unit.f87273a;
            case 13:
                Context context = (Context) obj;
                context.getClass();
                return new ReminderWidgetV2Item(context, null);
            case 14:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 15:
                return Unit.f87273a;
            case 16:
                return Unit.f87273a;
            case 17:
                ((f) obj).getClass();
                return Unit.f87273a;
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Unit.f87273a;
            case 20:
                ((List) obj).getClass();
                return Unit.f87273a;
            case 21:
                w.l("SaveRestaurantService", (Throwable) obj);
                return Unit.f87273a;
            case 22:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 23:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 24:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 25:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 26:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                k[] kVarArr = y.f8268a;
                a0 a0Var = androidx.compose.ui.semantics.w.f8261h;
                Unit unit = Unit.f87273a;
                b0Var.a(a0Var, unit);
                return unit;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 28:
                ((b0) obj).getClass();
                return Unit.f87273a;
            default:
                ((b0) obj).getClass();
                return Unit.f87273a;
        }
    }
}
