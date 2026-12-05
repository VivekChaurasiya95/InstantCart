package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import in.swiggy.android.dls.q;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridLayout f54658a;
    public final ItemStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f54659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f54660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f54661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f54662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f54663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f54665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f54666j;

    public e(GridLayout gridLayout, ItemStyle itemStyle, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        cVar.getClass();
        kVar.getClass();
        this.f54658a = gridLayout;
        this.b = itemStyle;
        this.f54659c = cVar;
        this.f54660d = kVar;
        final int i2 = 0;
        this.f54661e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i3 = i2;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
        final int i3 = 1;
        this.f54662f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i4 = i3;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
        final int i4 = 2;
        this.f54663g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i5 = i4;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
        final int i5 = 3;
        this.f54664h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i6 = i5;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
        final int i6 = 4;
        this.f54665i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i7 = i6;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
        final int i7 = 5;
        this.f54666j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ItemStyle itemStyle2;
                Object failure;
                ContainerStyle containerStyle;
                ContainerStyle containerStyle2;
                int i8 = i7;
                containerPadding = null;
                Padding containerPadding = null;
                containerColor = null;
                String containerColor = null;
                e eVar = this.b;
                switch (i8) {
                    case 0:
                        GridLayout gridLayout2 = eVar.f54658a;
                        if (gridLayout2 == null || (itemStyle2 = eVar.b) == null) {
                            return null;
                        }
                        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle2.getWidth(), itemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        dVar.f(eVar.f54659c);
                        return dVar;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.c(eVar.f54658a, eVar.f54659c);
                    case 2:
                        Lazy lazy = eVar.f54662f;
                        in.swiggy.android.mxn.e eVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).q;
                        in.swiggy.android.mxn.c cVar2 = ((in.swiggy.android.mxn.grid.nativemxn.c) lazy.getF87262a()).r;
                        if (eVar2 == null && cVar2 == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(eVar2, cVar2);
                    case 3:
                        GridLayout gridLayout3 = eVar.f54658a;
                        String backgroundColor = gridLayout3 != null ? gridLayout3.getBackgroundColor() : null;
                        int iQ = 0;
                        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
                            int iF = in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary");
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = Integer.valueOf(eVar.f54660d.t(iF, q.Theme_Swiggy_Instamart_Light));
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            iQ = ((Number) (failure instanceof Result.Failure ? 0 : failure)).intValue();
                            break;
                        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                            iQ = com.facebook.appevents.internal.e.Q(backgroundColor, 0);
                        }
                        return Integer.valueOf(iQ);
                    case 4:
                        GridLayout gridLayout4 = eVar.f54658a;
                        if (gridLayout4 != null && (containerStyle = gridLayout4.getContainerStyle()) != null) {
                            containerColor = containerStyle.getContainerColor();
                        }
                        return Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.W(containerColor));
                    default:
                        GridLayout gridLayout5 = eVar.f54658a;
                        if (gridLayout5 != null && (containerStyle2 = gridLayout5.getContainerStyle()) != null) {
                            containerPadding = containerStyle2.getContainerPadding();
                        }
                        float itemSpacing = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float left = containerPadding != null ? containerPadding.getLeft() : 0.0f;
                        float right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                        if (gridLayout5 != null) {
                            itemSpacing = gridLayout5.getItemSpacing();
                        }
                        return new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing);
                }
            }
        });
    }
}
