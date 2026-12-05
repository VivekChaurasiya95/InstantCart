package in.swiggy.android.compose.screen.host;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.widget.ImageView;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class o6 {
    public static dagger.internal.c A(dagger.internal.c cVar) {
        return dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(cVar, 3));
    }

    public static void B(com.google.common.collect.n0 n0Var, WidgetType widgetType) {
        n0Var.b(widgetType, new in.swiggy.android.widget.griddishfirst.items.factories.c(3));
    }

    public static void C(com.google.common.collect.n0 n0Var, WidgetType widgetType) {
        n0Var.b(widgetType, new in.swiggy.android.widget.griddishfirst.items.factories.c(4));
    }

    public static void D(com.google.common.collect.n0 n0Var, WidgetType widgetType) {
        n0Var.b(widgetType, new in.swiggy.android.widget.griddishfirst.items.factories.f());
    }

    public static int a(int i2, int i3, in.swiggy.android.dls.imageloading.e eVar) {
        return (eVar.hashCode() + i2) * i3;
    }

    public static int b(Restaurant restaurant, int i2, int i3) {
        return (restaurant.hashCode() + i2) * i3;
    }

    public static ImmutableMap c(com.google.common.collect.n0 n0Var, WidgetType widgetType) {
        n0Var.b(widgetType, new in.swiggy.android.widget.griddishfirst.items.factories.d());
        return n0Var.a();
    }

    public static dagger.internal.c d(dagger.internal.a aVar) {
        return dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(aVar, 5));
    }

    public static dagger.internal.c e(dagger.internal.a aVar, dagger.internal.c cVar, dagger.internal.e eVar, dagger.internal.e eVar2, in.swiggy.android.dagger.v1 v1Var) {
        return dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(aVar, v1Var, eVar, eVar2, cVar, 3));
    }

    public static dagger.internal.c f(dagger.internal.a aVar, dagger.internal.e eVar, dagger.internal.e eVar2, in.swiggy.android.dagger.v1 v1Var, in.swiggy.android.dagger.v1 v1Var2) {
        return dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(v1Var, aVar, eVar, v1Var2, eVar2, 4));
    }

    public static dagger.internal.c g(dagger.internal.a aVar, dagger.internal.e eVar, in.swiggy.android.dagger.v1 v1Var, in.swiggy.android.dagger.v1 v1Var2) {
        return dagger.internal.c.a(new in.swiggy.android.viewmodels.i(v1Var, v1Var2, aVar, eVar, 2));
    }

    public static dagger.internal.c h(dagger.internal.a aVar, in.swiggy.android.dagger.v1 v1Var, dagger.internal.e eVar) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(aVar, v1Var, eVar, 6));
    }

    public static dagger.internal.c i(dagger.internal.a aVar, in.swiggy.android.dagger.v1 v1Var, in.swiggy.android.dagger.v1 v1Var2) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(aVar, v1Var, v1Var2, 28));
    }

    public static dagger.internal.c j(dagger.internal.c cVar) {
        return dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(cVar, 1));
    }

    public static dagger.internal.c k(dagger.internal.c cVar, dagger.internal.a aVar, dagger.internal.e eVar, dagger.internal.e eVar2) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(cVar, aVar, eVar, eVar2, 19));
    }

    public static dagger.internal.c l(dagger.internal.e eVar) {
        return dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(eVar, 6));
    }

    public static dagger.internal.c m(dagger.internal.e eVar, dagger.internal.e eVar2, in.swiggy.android.dagger.v1 v1Var, in.swiggy.android.dagger.v1 v1Var2) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(v1Var, v1Var2, eVar, eVar2, 1));
    }

    public static in.swiggy.android.widget.griddishfirst.b n(com.google.common.collect.n0 n0Var, Class cls, in.swiggy.android.dovoucher.factory.a aVar) {
        n0Var.b(cls, aVar);
        return new in.swiggy.android.widget.griddishfirst.b();
    }

    public static String o(String str) {
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }

    public static String p(StringBuilder sb, TextColor textColor, String str) {
        sb.append(textColor);
        sb.append(str);
        return sb.toString();
    }

    public static String q(Locale locale, String str, Locale locale2) {
        locale.getClass();
        String upperCase = str.toUpperCase(locale2);
        upperCase.getClass();
        return upperCase;
    }

    public static List r(com.google.common.collect.n0 n0Var, Class cls, Class cls2, Class cls3, Class cls4) {
        n0Var.b(cls, in.swiggy.android.dagger.gifting.a.k());
        n0Var.b(cls2, in.swiggy.android.tejas.feature.trackv3.b.b());
        n0Var.b(cls3, in.swiggy.android.widget.grid.rxcards.view.di.a.f());
        n0Var.b(cls4, in.swiggy.android.tejas.feature.trackv3.b.n());
        return in.swiggy.android.tejas.feature.trackv3.b.e();
    }

    public static void s(Parcel parcel, int i2, Integer num) {
        parcel.writeInt(i2);
        parcel.writeInt(num.intValue());
    }

    public static void t(Parcel parcel, int i2, Long l2) {
        parcel.writeInt(i2);
        parcel.writeLong(l2.longValue());
    }

    public static void u(com.google.common.collect.n0 n0Var, WidgetType widgetType) {
        n0Var.b(widgetType, new in.swiggy.android.widget.griddishfirst.items.factories.c(1));
    }

    public static void v(com.google.common.collect.n0 n0Var, RxWidgetType rxWidgetType) {
        n0Var.b(rxWidgetType, new in.swiggy.android.widget.grid.rxcards.items.factories.d(0));
    }

    public static void w(ImageCard imageCard, in.swiggy.android.dls.imageloading.g gVar, String str, ImageView imageView) {
        gVar.a(str, imageView, new com.google.android.gms.dynamic.d(imageCard, 22));
    }

    public static /* synthetic */ void x(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            }
            if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else if (obj instanceof MediaDrm) {
                ((MediaDrm) obj).release();
                return;
            } else {
                kotlinx.io.a.w();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void y(StringBuilder sb, String str, String str2, TextColor textColor, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(textColor);
        sb.append(str3);
    }

    public static dagger.internal.c z(dagger.internal.a aVar, in.swiggy.android.dagger.v1 v1Var, dagger.internal.e eVar) {
        return dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(aVar, v1Var, eVar, 12));
    }
}
