package in.swiggy.android.menupage.widgetviewmodel;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import in.swiggy.android.filters_kit.FilterUiType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f57002a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        context.getClass();
        if (this.f57002a.b != FilterUiType.New) {
            return context.getDrawable(in.swiggy.android.menupage.h.bg_disabled_selected_chip);
        }
        float dimension = context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_8dp);
        float f2 = context.getResources().getDisplayMetrics().density;
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimension, dimension, dimension, dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        int[] iArr = {-1, Color.parseColor("#E2E2E7")};
        float[] fArr2 = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        return new in.swiggy.android.menupage.view.c(f2, fArr, iArr, fArr2);
    }
}
