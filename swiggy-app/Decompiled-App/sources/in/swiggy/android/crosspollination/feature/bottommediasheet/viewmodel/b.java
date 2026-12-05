package in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.accounts.components.ui.screen.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.crosspollination.f;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableBoolean f39152a;
    public final ObservableFloat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f39153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f39154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f39155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f39157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f39158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f39160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f39161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f39162l;

    public b(Context context, in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar, Function0 function0) {
        context.getClass();
        aVar.getClass();
        int i2 = 0;
        this.f39152a = new ObservableBoolean(false);
        float f2 = aVar.f39129c;
        e eVar = aVar.f39133g;
        CrossButton crossButton = aVar.b;
        this.b = new ObservableFloat(f2);
        MediaCreativeType mediaCreativeType = aVar.f39130d;
        this.f39153c = new ObservableBoolean(mediaCreativeType == MediaCreativeType.Image);
        this.f39154d = new ObservableBoolean(mediaCreativeType == MediaCreativeType.Lottie);
        this.f39155e = context.getDrawable(in.swiggy.android.commonsui.ui.f.transparent);
        this.f39156f = "BottomMediaSheetViewMod";
        this.f39157g = new ObservableField(eVar);
        int dimension = (int) context.getResources().getDimension(g.dimen_16dp);
        this.f39158h = new ObservableField(eVar.b.b(dimension, dimension, crossButton.getImageId()));
        this.f39159i = crossButton.getPosition() == CrossButtonPosition.TopLeft ? 51 : 53;
        int i3 = a.f39151a[crossButton.getPosition().ordinal()];
        int i4 = 8;
        int i5 = 2;
        if (i3 != 1 && i3 != 2) {
            i2 = 8;
        }
        this.f39160j = i2;
        this.f39161k = new n(i4, (Object) aVar, function0);
        this.f39162l = new f(new c(i5, function0, aVar));
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = aVar.f39134h;
        in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar3 = ((in.swiggy.android.crosspollination.feature.bottommediasheet.e) aVar2.f73384d).f39141h;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar4 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) aVar2.f73383c;
        String id = aVar4.getId();
        String str = (String) aVar2.b;
        String strH = aVar4.h();
        String widgetId = aVar4.getWidgetId();
        String requestId = aVar4.getRequestId();
        requestId.getClass();
        in.swiggy.android.analytics.interfaces.a aVar5 = aVar3.f39125a;
        String string = new z(o0.b(new Pair("engagementId", m.c(str)))).toString();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        aVar3.f39125a.a(aVar5.s(strH, "impression-animation", id, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
    }
}
