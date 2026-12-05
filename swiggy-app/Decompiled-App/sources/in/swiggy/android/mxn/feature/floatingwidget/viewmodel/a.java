package in.swiggy.android.mxn.feature.floatingwidget.viewmodel;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58855a;
    public final /* synthetic */ e b;

    public /* synthetic */ a(e eVar, int i2) {
        this.f58855a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayMetrics displayMetrics;
        int i2 = this.f58855a;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        e eVar = this.b;
        switch (i2) {
            case 0:
                Resources resources = eVar.f58859a.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    f2 = displayMetrics.density;
                }
                return Float.valueOf(f2);
            case 1:
                in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar = eVar.b.f58840d;
                Integer numValueOf = aVar != null ? Integer.valueOf(aVar.b()) : null;
                return Integer.valueOf((int) ((numValueOf == null || numValueOf.intValue() <= 0) ? eVar.f58859a.getResources().getDimension(g.dimen_150dp) : eVar.a() * numValueOf.intValue()));
            case 2:
                in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.a aVar2 = eVar.b.f58840d;
                Integer numValueOf2 = aVar2 != null ? Integer.valueOf(aVar2.a()) : null;
                return Integer.valueOf((int) ((numValueOf2 == null || numValueOf2.intValue() <= 0) ? eVar.f58859a.getResources().getDimension(g.dimen_170dp) : eVar.a() * numValueOf2.intValue()));
            case 3:
                PaddingInfo padding = eVar.b.b.getPadding();
                Float top = padding != null ? padding.getTop() : null;
                return Float.valueOf((top == null || top.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? eVar.f58859a.getResources().getDimension(g.dimen_neg_24dp) : -(eVar.a() * top.floatValue()));
            case 4:
                PaddingInfo padding2 = eVar.b.b.getPadding();
                Float end = padding2 != null ? padding2.getEnd() : null;
                return Float.valueOf((end == null || end.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? eVar.f58859a.getResources().getDimension(g.dimen_neg_24dp) : -(eVar.a() * end.floatValue()));
            case 5:
                in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar3 = eVar.b;
                String str = aVar3.f58838a;
                List list = aVar3.f58845i;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                return new in.swiggy.android.widget.multisizemxn.item.d(null, str, null, list, new a(eVar, 6), null, null, MlKitException.CODE_SCANNER_CANCELLED);
            default:
                Resources resources2 = eVar.f58859a.getResources();
                resources2.getClass();
                return resources2;
        }
    }
}
