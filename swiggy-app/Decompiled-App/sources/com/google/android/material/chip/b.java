package com.google.android.material.chip;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import in.swiggy.android.widget.instamart.item.component.a1;
import in.swiggy.dls.common_component_kit.view.CircleImageView;
import in.swiggy.dls.do_component_kit.offerwidget.v3.ArcCardView;
import in.swiggy.dls.im.componentkit.stackedWidget.k;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22045a;
    public final Object b;

    public b(ViewOutlineProvider viewOutlineProvider) {
        this.f22045a = 1;
        viewOutlineProvider.getClass();
        this.b = viewOutlineProvider;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i2 = this.f22045a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = ((Chip) obj).f22026e;
                if (dVar == null) {
                    outline.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    dVar.getOutline(outline);
                }
                break;
            case 1:
                if (view != null && outline != null) {
                    ((ViewOutlineProvider) obj).getOutline(view, outline);
                    outline.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    break;
                }
                break;
            case 2:
                if (outline != null) {
                    outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, ((a1) obj).p);
                }
                break;
            case 3:
                view.getClass();
                outline.getClass();
                Rect rect = new Rect();
                ((CircleImageView) obj).b.roundOut(rect);
                outline.setRoundRect(rect, rect.width() / 2.0f);
                break;
            case 4:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ArcCardView) obj).getCornerRadius());
                break;
            default:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((k) obj).b);
                break;
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f22045a = i2;
        this.b = obj;
    }
}
