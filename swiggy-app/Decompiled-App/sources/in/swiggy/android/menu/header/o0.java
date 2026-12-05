package in.swiggy.android.menu.header;

import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.CustomIcon;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements in.swiggy.android.mvvm.base.a {
    public final Lazy A;
    public final androidx.swiperefreshlayout.widget.i B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f55956a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OrderabilityCommunication f55957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f55958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f55959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.grouporder.a f55961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f55962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f55963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f55964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f55965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f55966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f55967m;
    public final ObservableField n;
    public final ObservableField o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final ObservableInt t;
    public final ObservableBoolean u;
    public final ObservableInt v;
    public final ObservableInt w;
    public final ObservableInt x;
    public final ObservableInt y;
    public final ObservableBoolean z;

    public o0(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, OrderabilityCommunication orderabilityCommunication, boolean z, boolean z2, boolean z3, in.swiggy.grouporder.a aVar, ViewType viewType, int i2) {
        CustomIcon bgInfo;
        CustomIcon bgInfo2;
        TextMessage subTitle;
        String text;
        TextMessage title;
        String text2;
        CustomIcon bgInfo3;
        String iconImage;
        TextMessage message;
        String text3;
        viewType = (i2 & 256) != 0 ? ViewType.VIEW_TYPE_INVALID : viewType;
        aVar.getClass();
        this.f55956a = kVar;
        this.b = cVar;
        this.f55957c = orderabilityCommunication;
        this.f55958d = z;
        this.f55959e = z2;
        this.f55960f = z3;
        this.f55961g = aVar;
        String str = "";
        this.f55962h = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null || (text3 = message.getText()) == null) ? "" : text3;
        this.f55963i = (orderabilityCommunication == null || (bgInfo3 = orderabilityCommunication.getBgInfo()) == null || (iconImage = bgInfo3.getIconImage()) == null) ? "" : iconImage;
        final int i3 = 0;
        this.f55964j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.n0
            public final /* synthetic */ o0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CustomIcon bgInfo4;
                CustomIcon bgInfo5;
                int i4 = i3;
                o0 o0Var = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = o0Var.b;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), o0Var.f55963i);
                    case 1:
                        OrderabilityCommunication orderabilityCommunication2 = o0Var.f55957c;
                        String endColor = null;
                        int iV = in.swiggy.android.instamart_widgets.di.b.V((orderabilityCommunication2 == null || (bgInfo5 = orderabilityCommunication2.getBgInfo()) == null) ? null : bgInfo5.getStartColor(), 0);
                        if (orderabilityCommunication2 != null && (bgInfo4 = orderabilityCommunication2.getBgInfo()) != null) {
                            endColor = bgInfo4.getEndColor();
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iV, in.swiggy.android.instamart_widgets.di.b.V(endColor, 0)});
                        gradientDrawable.setCornerRadius(o0Var.f55956a.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                        return gradientDrawable;
                    default:
                        return ((in.swiggy.android.commons.utils.contextservice.b) o0Var.b).u().z();
                }
            }
        });
        final char c2 = 1 == true ? 1 : 0;
        this.f55965k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.n0
            public final /* synthetic */ o0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CustomIcon bgInfo4;
                CustomIcon bgInfo5;
                int i4 = c2;
                o0 o0Var = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = o0Var.b;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), o0Var.f55963i);
                    case 1:
                        OrderabilityCommunication orderabilityCommunication2 = o0Var.f55957c;
                        String endColor = null;
                        int iV = in.swiggy.android.instamart_widgets.di.b.V((orderabilityCommunication2 == null || (bgInfo5 = orderabilityCommunication2.getBgInfo()) == null) ? null : bgInfo5.getStartColor(), 0);
                        if (orderabilityCommunication2 != null && (bgInfo4 = orderabilityCommunication2.getBgInfo()) != null) {
                            endColor = bgInfo4.getEndColor();
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iV, in.swiggy.android.instamart_widgets.di.b.V(endColor, 0)});
                        gradientDrawable.setCornerRadius(o0Var.f55956a.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                        return gradientDrawable;
                    default:
                        return ((in.swiggy.android.commons.utils.contextservice.b) o0Var.b).u().z();
                }
            }
        });
        this.f55966l = viewType == ViewType.VIEW_TYPE_INVALID;
        this.f55967m = new ObservableField(Float.valueOf(1.0f));
        this.n = new ObservableField();
        this.o = new ObservableField();
        this.p = (orderabilityCommunication == null || (title = orderabilityCommunication.getTitle()) == null || (text2 = title.getText()) == null) ? "" : text2;
        if (orderabilityCommunication != null && (subTitle = orderabilityCommunication.getSubTitle()) != null && (text = subTitle.getText()) != null) {
            str = text;
        }
        this.q = str;
        String endColor = null;
        this.r = (orderabilityCommunication == null || (bgInfo2 = orderabilityCommunication.getBgInfo()) == null) ? null : bgInfo2.getStartColor();
        if (orderabilityCommunication != null && (bgInfo = orderabilityCommunication.getBgInfo()) != null) {
            endColor = bgInfo.getEndColor();
        }
        this.s = endColor;
        this.t = new ObservableInt(8);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableInt();
        this.w = new ObservableInt();
        this.x = new ObservableInt();
        this.y = new ObservableInt();
        this.z = new ObservableBoolean(false);
        final int i4 = 2;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.n0
            public final /* synthetic */ o0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CustomIcon bgInfo4;
                CustomIcon bgInfo5;
                int i5 = i4;
                o0 o0Var = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = o0Var.b;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), o0Var.f55963i);
                    case 1:
                        OrderabilityCommunication orderabilityCommunication2 = o0Var.f55957c;
                        String endColor2 = null;
                        int iV = in.swiggy.android.instamart_widgets.di.b.V((orderabilityCommunication2 == null || (bgInfo5 = orderabilityCommunication2.getBgInfo()) == null) ? null : bgInfo5.getStartColor(), 0);
                        if (orderabilityCommunication2 != null && (bgInfo4 = orderabilityCommunication2.getBgInfo()) != null) {
                            endColor2 = bgInfo4.getEndColor();
                        }
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{iV, in.swiggy.android.instamart_widgets.di.b.V(endColor2, 0)});
                        gradientDrawable.setCornerRadius(o0Var.f55956a.s(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                        return gradientDrawable;
                    default:
                        return ((in.swiggy.android.commons.utils.contextservice.b) o0Var.b).u().z();
                }
            }
        });
        this.B = new androidx.swiperefreshlayout.widget.i(this, 8);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        TextMessage message;
        Lazy lazy = this.A;
        in.swiggy.android.mvvm.services.k kVar = this.f55956a;
        boolean z = this.f55959e;
        ObservableInt observableInt = this.v;
        if (z) {
            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp);
            Integer num = (Integer) lazy.getF87262a();
            num.getClass();
            observableInt.f(num.intValue() + iN);
        } else {
            int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            Integer num2 = (Integer) lazy.getF87262a();
            num2.getClass();
            observableInt.f(num2.intValue() + iN2);
        }
        boolean z2 = this.f55958d;
        ObservableInt observableInt2 = this.w;
        if (z2) {
            observableInt2.f(kVar.a(in.swiggy.android.commonsui.ui.f.white50));
        } else {
            observableInt2.f(kVar.a(com.swiggy.lynx.b.black30));
        }
        String str = this.r;
        String str2 = this.p;
        if (str != null && this.s != null) {
            boolean zZ0 = com.google.android.play.core.appupdate.b.z0(str2);
            ObservableInt observableInt3 = this.t;
            if (zZ0 || com.google.android.play.core.appupdate.b.z0(this.q)) {
                observableInt3.f(0);
            } else {
                observableInt3.f(8);
            }
            this.u.f(true);
        }
        boolean zZ1 = com.google.android.play.core.appupdate.b.z0(str2);
        ObservableInt observableInt4 = this.y;
        ObservableInt observableInt5 = this.x;
        if (zZ1) {
            observableInt5.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_26dp));
            observableInt4.f(1);
        } else {
            observableInt5.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            observableInt4.f(2);
        }
        boolean z3 = this.f55960f;
        ObservableField observableField = this.o;
        ObservableField observableField2 = this.n;
        if (z3 && this.f55966l) {
            observableField2.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f("text_color_med_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            observableField.f(TextStyle.BODY3_MEDIUM);
            return;
        }
        OrderabilityCommunication orderabilityCommunication = this.f55957c;
        String strF = in.swiggy.android.commons.utils.p.f((orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getColor());
        if (strF == null) {
            strF = "negative";
        }
        observableField2.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
        observableField.f(TextStyle.BODY1_MEDIUM);
    }
}
