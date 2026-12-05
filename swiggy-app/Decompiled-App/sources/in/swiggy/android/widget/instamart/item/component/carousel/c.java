package in.swiggy.android.widget.instamart.item.component.carousel;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.ui.PlayerView;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.items.d0;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.f0;
import in.swiggy.dls.im.componentkit.items.j1;
import java.math.BigInteger;
import java.util.HashMap;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f73925a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f73926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f73927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f73928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f73929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f73930g;

    public c(in.swiggy.android.widget.instamart.item.component.reels.b bVar, BusinessLine businessLine, String str, int i2) {
        this.b = bVar;
        this.f73926c = businessLine;
        this.f73927d = str;
        this.f73925a = i2;
        final int i3 = 0;
        this.f73928e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.list.paging.e
            public final /* synthetic */ in.swiggy.android.widget.instamart.item.component.carousel.c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.widget.instamart.item.component.carousel.c cVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.h((BusinessLine) cVar.f73926c))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                    case 1:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.c())), new in.swiggy.android.widget.faq.compose.a(cVar, 21), null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
                    default:
                        int i5 = cVar.f73925a;
                        Integer numValueOf = Integer.valueOf(i5);
                        if (i5 == 0) {
                            numValueOf = null;
                        }
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.g(numValueOf != null ? numValueOf.intValue() : in.swiggy.android.pagination.e.ic_listing_footer, (String) cVar.f73927d))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                }
            }
        });
        final int i4 = 1;
        this.f73929f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.list.paging.e
            public final /* synthetic */ in.swiggy.android.widget.instamart.item.component.carousel.c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                in.swiggy.android.widget.instamart.item.component.carousel.c cVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.h((BusinessLine) cVar.f73926c))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                    case 1:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.c())), new in.swiggy.android.widget.faq.compose.a(cVar, 21), null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
                    default:
                        int i6 = cVar.f73925a;
                        Integer numValueOf = Integer.valueOf(i6);
                        if (i6 == 0) {
                            numValueOf = null;
                        }
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.g(numValueOf != null ? numValueOf.intValue() : in.swiggy.android.pagination.e.ic_listing_footer, (String) cVar.f73927d))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                }
            }
        });
        final int i5 = 2;
        this.f73930g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.list.paging.e
            public final /* synthetic */ in.swiggy.android.widget.instamart.item.component.carousel.c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                in.swiggy.android.widget.instamart.item.component.carousel.c cVar = this.b;
                switch (i6) {
                    case 0:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.h((BusinessLine) cVar.f73926c))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                    case 1:
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.c())), new in.swiggy.android.widget.faq.compose.a(cVar, 21), null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65532);
                    default:
                        int i7 = cVar.f73925a;
                        Integer numValueOf = Integer.valueOf(i7);
                        if (i7 == 0) {
                            numValueOf = null;
                        }
                        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.pagination.compose.g(numValueOf != null ? numValueOf.intValue() : in.swiggy.android.pagination.e.ic_listing_footer, (String) cVar.f73927d))), null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                }
            }
        });
    }

    public static void c(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            com.google.gson.internal.c.t(w.D("'", str, "' must consist of exactly 2 (non-null) values"));
        }
    }

    public void a(int i2, int i3) {
        View view = (View) this.b;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(i2, i3);
        }
        if (layoutParams2.width == i2 && layoutParams2.height == i3) {
            return;
        }
        layoutParams2.width = i2;
        layoutParams2.height = i3;
        view.setLayoutParams(layoutParams2);
    }

    public void b(int i2, f0 f0Var, h hVar, g gVar, int i3, int i4, Function0 function0, Drawable drawable) {
        Triple triple;
        View view = (View) this.b;
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.f73927d;
        hVar.getClass();
        gVar.getClass();
        d();
        this.f73925a = i2;
        boolean z = f0Var instanceof e0;
        this.f73929f = z ? (e0) f0Var : null;
        if (f0Var instanceof d0) {
            d0 d0Var = (d0) f0Var;
            String str = d0Var.f83802a;
            HashMap map = d0Var.f83803c;
            Integer num = d0Var.b;
            triple = new Triple(str, map, Integer.valueOf(num != null ? num.intValue() : in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp));
        } else {
            if (!z) {
                p.j();
                return;
            }
            triple = new Triple(((e0) f0Var).f83818d, null, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp));
        }
        String str2 = (String) triple.f87271a;
        HashMap map2 = (HashMap) triple.b;
        int iIntValue = ((Number) triple.f87272c).intValue();
        PlayerView playerView = (PlayerView) this.f73928e;
        if (playerView != null) {
            playerView.setVisibility(8);
        }
        appCompatImageView.setVisibility(0);
        appCompatImageView.bringToFront();
        if (drawable != null) {
            appCompatImageView.setBackground(drawable);
        } else {
            appCompatImageView.setBackgroundResource(iIntValue);
        }
        if (i4 < 1) {
            i4 = 1;
        }
        if (i3 < 1) {
            i3 = 1;
        }
        gVar.a(hVar.a(str2, i4, i3, map2), appCompatImageView, ListingMediaPagerView.K);
        view.setOnClickListener(function0 != null ? new in.swiggy.android.commonsui.view.errorview.a(14, function0) : null);
        view.setClickable(function0 != null);
    }

    public void d() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.f73927d;
        j1 j1Var = (j1) this.f73930g;
        if (j1Var != null) {
            j1Var.releasePlayer();
        }
        this.f73930g = null;
        PlayerView playerView = (PlayerView) this.f73928e;
        if (playerView != null) {
            playerView.setVisibility(8);
        }
        appCompatImageView.setVisibility(0);
        appCompatImageView.bringToFront();
    }

    public c(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i2) {
        c(bigIntegerArr, "v1");
        c(bigIntegerArr2, "v2");
        this.b = bigIntegerArr[0];
        this.f73926c = bigIntegerArr[1];
        this.f73927d = bigIntegerArr2[0];
        this.f73928e = bigIntegerArr2[1];
        this.f73929f = bigInteger;
        this.f73930g = bigInteger2;
        this.f73925a = i2;
    }

    public c(View view) {
        this.b = view;
        this.f73926c = (ViewStub) view.findViewById(d.playerViewStub);
        View viewFindViewById = view.findViewById(d.restaurant_image);
        viewFindViewById.getClass();
        this.f73927d = (AppCompatImageView) viewFindViewById;
        this.f73928e = (PlayerView) view.findViewById(d.playerViewLayout);
        this.f73925a = -1;
    }
}
