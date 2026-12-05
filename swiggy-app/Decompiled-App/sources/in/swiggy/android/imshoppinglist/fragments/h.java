package in.swiggy.android.imshoppinglist.fragments;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f53069a;
    public final /* synthetic */ ShoppingListResultsFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeView f53070c;

    public h(float f2, ShoppingListResultsFragment shoppingListResultsFragment, ComposeView composeView) {
        this.f53069a = f2;
        this.b = shoppingListResultsFragment;
        this.f53070c = composeView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view != null) {
            Path path = new Path();
            path.moveTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            path.lineTo(view.getWidth(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float width = view.getWidth();
            float height = view.getHeight();
            float f2 = this.f53069a;
            path.lineTo(width, height - f2);
            path.quadTo(view.getWidth(), view.getHeight(), view.getWidth() - f2, view.getHeight());
            path.lineTo(f2, view.getHeight());
            path.quadTo(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getHeight() - f2);
            path.close();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 > 30) {
                if (outline != null) {
                    outline.setPath(path);
                    return;
                }
                return;
            }
            if (i2 == 30) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f2);
                    return;
                }
                return;
            }
            dagger.a aVar = this.b.e1;
            if (aVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar.get())).u().z();
            numZ.getClass();
            this.f53070c.setPadding(0, numZ.intValue(), 0, 0);
            if (outline != null) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f2);
            }
        }
    }
}
