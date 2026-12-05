package in.swiggy.android.mxn.grid.viewmodels;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59539a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(f0 f0Var, RecyclerView recyclerView) {
        this.f59539a = 4;
        this.b = recyclerView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View childAt;
        View childAt2;
        int i2 = this.f59539a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                GridImageItem gridImageItem = dVar.n;
                String str = dVar.o;
                String str2 = dVar.r;
                AnalyticsData analytics = gridImageItem.getAnalytics();
                Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
                if (extraData == null || extraData.isEmpty()) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, str);
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                AnalyticsData analytics2 = gridImageItem.getAnalytics();
                Map<String, String> extraData2 = analytics2 != null ? analytics2.getExtraData() : null;
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str2, str, extraData2);
            case 1:
                WidgetBorder widgetBorder = (WidgetBorder) obj;
                return Integer.valueOf(com.facebook.appevents.internal.e.Q(widgetBorder != null ? widgetBorder.getColor() : null, 0));
            case 2:
                return Float.valueOf(com.google.android.play.core.appupdate.b.Q(28.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) obj)).f31949a));
            case 3:
                c0 c0Var = (c0) obj;
                return StringsKt.T(c0Var.u) ? "" : in.swiggy.android.commons.utils.contextservice.c.i(c0Var.p, 0, 192, c0Var.f59540a, c0Var.b, c0Var.u, false, false);
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                int width = recyclerView.getWidth();
                int childCount = recyclerView.getChildCount() - 1;
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        childAt = recyclerView.getChildAt(i3);
                        i3++;
                        View childAt3 = recyclerView.getChildAt(i3);
                        if (childAt.getRight() == 0 && childAt3.getLeft() == 0) {
                            int i4 = width - 100;
                            int i5 = width + 100;
                            int right = childAt3.getRight();
                            if (i4 > right || right > i5) {
                            }
                        }
                    } else {
                        childAt = null;
                    }
                }
                if (childAt == null) {
                    return null;
                }
                ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup != null && (childAt2 = viewGroup.getChildAt(0)) != null) {
                    childAt = childAt2;
                }
                childAt.setTranslationX(-25.0f);
                androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(childAt, androidx.dynamicanimation.animation.h.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                iVar.c(50.0f);
                iVar.a(0.75f);
                hVar.f10512l = iVar;
                hVar.h();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f59539a = i2;
        this.b = obj;
    }
}
