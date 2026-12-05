package in.swiggy.android.utils;

import android.os.Parcelable;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarViewState;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicatorViewState;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicatorViewState;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Parcelable f68084a;
    public final Parcelable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Parcelable f68085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Parcelable f68086d;

    public q(Parcelable parcelable, DotIndicatorViewState dotIndicatorViewState, GridScrollBarViewState gridScrollBarViewState, PageNumberIndicatorViewState pageNumberIndicatorViewState) {
        this.f68084a = parcelable;
        this.b = dotIndicatorViewState;
        this.f68085c = gridScrollBarViewState;
        this.f68086d = pageNumberIndicatorViewState;
    }
}
