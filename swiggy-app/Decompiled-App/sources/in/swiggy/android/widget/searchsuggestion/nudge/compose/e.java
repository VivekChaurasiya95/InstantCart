package in.swiggy.android.widget.searchsuggestion.nudge.compose;

import android.view.ViewParent;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.text.x0;
import com.google.android.gms.maps.MapView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalRestaurantHighlightsV2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widgetitem.dishfirst.j;
import in.swiggy.android.widgetitem.dishfirst.p;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78276a;

    public /* synthetic */ e(int i2) {
        this.f78276a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String name2;
        String name3;
        switch (this.f78276a) {
            case 0:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 1:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b bVar = (in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b) obj;
                bVar.getClass();
                return bVar.f78291a;
            case 3:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 4:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 5:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 6:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 7:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.f(1);
                return Unit.f87273a;
            case 8:
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                return ((c2) h0Var.f69889a.getValue()).k();
            case 9:
                MapView mapView = (MapView) obj;
                mapView.getClass();
                mapView.e();
                mapView.c();
                return Unit.f87273a;
            case 10:
                String str = (String) obj;
                str.getClass();
                return str;
            case 11:
                return Unit.f87273a;
            case 12:
                LocalRestaurantHighlightsV2 localRestaurantHighlightsV2 = (LocalRestaurantHighlightsV2) obj;
                localRestaurantHighlightsV2.getClass();
                return localRestaurantHighlightsV2.getTitle();
            case 13:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey() + "=" + entry.getValue();
            case 14:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 15:
                Throwable th = (Throwable) obj;
                if (in.swiggy.android.widgetitem.dishfirst.h.class.isAnonymousClass()) {
                    name = in.swiggy.android.widgetitem.dishfirst.h.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.widgetitem.dishfirst.h.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
                return Unit.f87273a;
            case 16:
                w.l("DishFirstCompactItemViewModel", (Throwable) obj);
                return Unit.f87273a;
            case 17:
                Throwable th2 = (Throwable) obj;
                if (j.class.isAnonymousClass()) {
                    name2 = j.class.getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = j.class.getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                w.l(name2, th2);
                return Unit.f87273a;
            case 18:
                Throwable th3 = (Throwable) obj;
                if (p.class.isAnonymousClass()) {
                    name3 = p.class.getName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(name3.length() - 23, name3.length());
                    }
                } else {
                    name3 = p.class.getSimpleName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(0, 23);
                    }
                }
                w.l(name3, th3);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 20:
                ((x0) obj).getClass();
                return Unit.f87273a;
            case 21:
                ((in.swiggy.dls.componentkit.menuitem.uistate.a) obj).getClass();
                return Unit.f87273a;
            case 22:
                ((in.swiggy.dls.componentkit.menuitem.uistate.b) obj).getClass();
                return Unit.f87273a;
            case 23:
                ((in.swiggy.dls.componentkit.nuggets.imagechicletcard.uistate.a) obj).getClass();
                return Unit.f87273a;
            case 24:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                float fV0 = dVar.v0(1.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) - dVar.U(com.google.android.gms.dynamite.f.n0(0.5d));
                dVar.w(in.swiggy.dls.componentkit.orderitemcard.ui.a.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))), (496 & 8) != 0 ? 0.0f : fV0, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 25:
                ViewParent viewParent = (ViewParent) obj;
                int i2 = RestaurantCardItem.s;
                viewParent.getClass();
                return viewParent.getParent();
            case 26:
                String str3 = (String) obj;
                str3.getClass();
                return CollectionsKt.b0(StringsKt__StringsKt.split$default(StringsKt.u0(str3).toString(), new String[]{" "}, false, 0, 6, null), " ", null, null, new e(27), 30);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String str4 = (String) obj;
                str4.getClass();
                return in.swiggy.android.dodineoutwidgets.di.a.j(StringsKt.u0(str4).toString());
            case 28:
                BusinessLineType businessLineType = (BusinessLineType) obj;
                int i3 = TransitioningSearchBar.f82221g;
                businessLineType.getClass();
                return businessLineType.name();
            default:
                BusinessLineType businessLineType2 = (BusinessLineType) obj;
                int i4 = TransitioningSearchBar.f82221g;
                businessLineType2.getClass();
                return businessLineType2.name();
        }
    }

    public /* synthetic */ e(in.swiggy.android.widget.commons.d dVar, int i2) {
        this.f78276a = i2;
    }
}
