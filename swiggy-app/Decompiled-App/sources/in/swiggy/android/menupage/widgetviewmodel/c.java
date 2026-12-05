package in.swiggy.android.menupage.widgetviewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.listingkit.widgets.d implements s, in.swiggy.android.listingkit.interfaces.b {
    public final ObservableField A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final Lazy E;
    public final Lazy F;
    public final String G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.progressivebanner.c f56990a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f56992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f56995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f56996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f56997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Banner f56998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f56999k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f57000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f57001m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final Padding q;
    public final Padding r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public c(in.swiggy.android.tejas.feature.home.model.progressivebanner.c cVar, String str, int i2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.listingkit.handlers.c cVar3) {
        String altText;
        String altTextCta;
        String color;
        String text;
        String color2;
        String text2;
        str.getClass();
        kVar.getClass();
        cVar2.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f56990a = cVar;
        this.b = str;
        this.f56991c = i2;
        this.f56992d = kVar;
        this.f56993e = cVar2;
        this.f56994f = aVar;
        this.f56995g = bVar;
        this.f56996h = cVar3;
        Banner bannerA = cVar.a().a();
        this.f56998j = bannerA;
        TextMessage title = bannerA.getTitle();
        String str2 = "";
        ObservableField observableField = new ObservableField((title == null || (text2 = title.getText()) == null) ? "" : text2);
        this.f56999k = observableField;
        TextMessage title2 = bannerA.getTitle();
        this.f57000l = new ObservableField(in.swiggy.android.dlsutils.e.c((title2 == null || (color2 = title2.getColor()) == null) ? "text_color_med_emphasis" : color2, "text_color_high_emphasis"));
        this.f57001m = new ObservableField(TextStyle.DISCOUNT_BODY1);
        TextMessage subtitle = bannerA.getSubtitle();
        ObservableField observableField2 = new ObservableField((subtitle == null || (text = subtitle.getText()) == null) ? "" : text);
        this.n = observableField2;
        TextMessage subtitle2 = bannerA.getSubtitle();
        this.o = new ObservableField(in.swiggy.android.dlsutils.e.c((subtitle2 == null || (color = subtitle2.getColor()) == null) ? "text_color_high_emphasis" : color, "text_color_high_emphasis"));
        this.p = new ObservableField(TextStyle.BODY3_BOLD);
        this.q = cVar.a().d();
        ContainerStyle containerStyleB = cVar.a().b();
        this.r = containerStyleB != null ? containerStyleB.getContainerPadding() : null;
        final int i3 = 0;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i4 = 1;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i5 = 2;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i6 = 3;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i7 = 4;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i8 = 5;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i9 = 6;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i10 = 7;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        Boolean bool = Boolean.TRUE;
        this.A = new ObservableField(bool);
        this.B = new ObservableField(bool);
        this.C = new ObservableField(Float.valueOf(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_35dp)));
        AccessibilityData accessibility = bannerA.getAccessibility();
        if (accessibility == null || (altText = accessibility.getAltText()) == null) {
            altText = observableField.b + " " + observableField2.b;
        }
        this.D = new ObservableField(altText);
        final int i11 = 8;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        final int i12 = 9;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.widgetviewmodel.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                float top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                c cVar4 = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar4.f56993e;
                        Padding padding = cVar4.q;
                        if (padding != null) {
                            top = padding.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar4.f56993e;
                        Padding padding2 = cVar4.q;
                        if (padding2 != null) {
                            top = padding2.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar4.f56993e;
                        Padding padding3 = cVar4.q;
                        if (padding3 != null) {
                            top = padding3.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar7).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar8 = cVar4.f56993e;
                        Padding padding4 = cVar4.q;
                        if (padding4 != null) {
                            top = padding4.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar8).f31949a));
                    case 4:
                        in.swiggy.android.commons.utils.contextservice.c cVar9 = cVar4.f56993e;
                        Padding padding5 = cVar4.r;
                        if (padding5 != null) {
                            top = padding5.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar9).f31949a));
                    case 5:
                        in.swiggy.android.commons.utils.contextservice.c cVar10 = cVar4.f56993e;
                        Padding padding6 = cVar4.r;
                        if (padding6 != null) {
                            top = padding6.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar10).f31949a));
                    case 6:
                        in.swiggy.android.commons.utils.contextservice.c cVar11 = cVar4.f56993e;
                        Padding padding7 = cVar4.r;
                        if (padding7 != null) {
                            top = padding7.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar11).f31949a));
                    case 7:
                        in.swiggy.android.commons.utils.contextservice.c cVar12 = cVar4.f56993e;
                        Padding padding8 = cVar4.r;
                        if (padding8 != null) {
                            top = padding8.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, ((in.swiggy.android.commons.utils.contextservice.b) cVar12).f31949a));
                    case 8:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_down_button);
                    default:
                        return cVar4.f56992d.getString(in.swiggy.android.menupage.k.thumbs_up_button);
                }
            }
        });
        AccessibilityData accessibility2 = bannerA.getAccessibility();
        if (accessibility2 != null && (altTextCta = accessibility2.getAltTextCta()) != null) {
            str2 = altTextCta;
        }
        this.G = str2;
    }

    public final void F0(String str) {
        String requestId;
        in.swiggy.android.tejas.feature.home.model.progressivebanner.c cVar = this.f56990a;
        String strC = cVar.a().c();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = cVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String strC2 = cVar.a().c();
        aVar.getClass();
        this.f56994f.d(this.f56994f.s(this.b, str, strC, this.f56991c, "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strC2)));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String requestId;
        this.f56995g.c(CappingMode.VIEW, x());
        String str = this.f56997i ? "veg-auto-apply" : "non-veg-auto-apply";
        in.swiggy.android.tejas.feature.home.model.progressivebanner.c cVar = this.f56990a;
        String strC = cVar.a().c();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = cVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String strC2 = cVar.a().c();
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strC2);
        mapC.put("widget_category", str);
        this.f56994f.a(this.f56994f.s(this.b, "impression-auto-apply-widget", strC, this.f56991c, "-", mapC));
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final boolean v() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        Banner banner = this.f56998j;
        String entityId = banner.getEntityId();
        if (entityId == null) {
            entityId = "";
        }
        String entityType = banner.getEntityType();
        return new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", banner.getFrequencyCapping(), true);
    }
}
