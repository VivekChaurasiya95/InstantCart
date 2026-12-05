package in.swiggy.android.feature.explicitSignals.viewmodels;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import in.swiggy.android.apputils.models.ExplicitSignalConfigDetails;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.widget.restaurant.commons.services.i;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f48687a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f48688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f48689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f48690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f48692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f48693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f48694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f48695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f48696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.buttonicon.a f48697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f48698m;
    public final Handler n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final Lazy s;

    public d(RestaurantEntity restaurantEntity, int i2, i iVar, in.swiggy.android.analytics.interfaces.a aVar, k kVar, String str, in.swiggy.android.listingkit.handlers.c cVar, int i3) {
        restaurantEntity.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar.getClass();
        str.getClass();
        this.f48687a = restaurantEntity;
        this.b = i2;
        this.f48688c = iVar;
        this.f48689d = aVar;
        this.f48690e = kVar;
        this.f48691f = str;
        this.f48692g = cVar;
        this.f48693h = i3;
        kVar.getString(in.swiggy.android.foodcommons.i.hide_error_message);
        this.f48694i = new ObservableField();
        this.f48695j = new ObservableField();
        this.f48696k = true;
        this.f48697l = new in.swiggy.dls.componentkit.buttonicon.a(kVar.f(in.swiggy.android.foodcommons.d.undo_icon));
        this.f48698m = new ObservableField();
        this.n = new Handler(Looper.getMainLooper());
        this.o = new ObservableField();
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.r = new ObservableField();
        this.s = LazyKt.lazy(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 20));
    }

    public final void a() {
        RestaurantEntity restaurantEntity = this.f48687a;
        String str = restaurantEntity.getData().mId;
        Map mapB = b();
        in.swiggy.android.analytics.interfaces.a aVar = this.f48689d;
        aVar.d(aVar.s(this.f48691f, "click-hide-comm", str, this.b, "Hide Restaurant", mapB));
        if (this.f48696k) {
            String str2 = restaurantEntity.getData().mId;
            int i2 = this.b;
            Map mapB2 = b();
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f48689d;
            aVar2.d(aVar2.v(i2, this.f48691f, "click-close-hide-comm", str2, mapB2));
        }
        this.f48696k = true;
        in.swiggy.android.listingkit.handlers.c cVar = this.f48692g;
        if (cVar != null) {
            cVar.I2(e.f48699a, this);
        }
    }

    public final Map b() {
        return (Map) this.s.getF87262a();
    }

    public final void c() {
        this.f48694i.f(RestaurantState.FEEDBACK_RECEIVED);
        in.swiggy.android.apputils.models.a aVarA = this.f48688c.a();
        this.f48695j.f(aVarA != null ? aVarA.getFeedbackReceived() : null);
        this.n.postDelayed(new in.swiggy.android.commonsui.swipeslider.e(this, 19), 5000L);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        ObservableField observableField = this.f48694i;
        RestaurantState restaurantState = (RestaurantState) observableField.b;
        int i2 = -1;
        int i3 = restaurantState == null ? -1 : c.f48686a[restaurantState.ordinal()];
        RestaurantEntity restaurantEntity = this.f48687a;
        if (i3 == -1 || i3 == 1) {
            this.n.removeCallbacksAndMessages(null);
            observableField.f(RestaurantState.HIDDEN);
            in.swiggy.android.apputils.models.a aVarA = this.f48688c.a();
            ExplicitSignalConfigDetails hiddenCard = aVarA != null ? aVarA.getHiddenCard() : null;
            ObservableField observableField2 = this.f48695j;
            observableField2.f(hiddenCard);
            ExplicitSignalConfigDetails explicitSignalConfigDetails = (ExplicitSignalConfigDetails) observableField2.b;
            String str = explicitSignalConfigDetails != null ? explicitSignalConfigDetails.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String() : null;
            if (str == null || StringsKt.T(str)) {
                string = "";
            } else {
                string = StringsKt.u0(str).toString();
                int length = string.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        i4 = -1;
                        break;
                    } else if (string.charAt(i4) == '{') {
                        break;
                    } else {
                        i4++;
                    }
                }
                int length2 = string.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i5 = length2 - 1;
                        if (string.charAt(length2) == '}') {
                            i2 = length2;
                            break;
                        } else if (i5 < 0) {
                            break;
                        } else {
                            length2 = i5;
                        }
                    }
                }
                if (i4 >= 0 && i2 >= 0 && i4 <= string.length() && i2 <= string.length() && i4 <= i2) {
                    string = StringsKt.Y(new StringBuilder(string), i4, i2 + 1) + restaurantEntity.getData().mName;
                }
            }
            this.f48698m.f(string);
        } else {
            if (i3 != 2) {
                p.j();
                return;
            }
            c();
        }
        String str2 = restaurantEntity.getData().mName;
        int i6 = in.swiggy.android.foodcommons.i.card_a11y_text_first;
        k kVar = this.f48690e;
        String string2 = kVar.getString(i6);
        String str3 = restaurantEntity.getData().mName;
        String string3 = kVar.getString(in.swiggy.android.foodcommons.i.card_a11y_text_second);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" ");
        sb.append(string2);
        sb.append(" ");
        sb.append(str3);
        this.o.f(new in.swiggy.android.dls.a(l.v(sb, " ", string3), ""));
        this.p.f(new in.swiggy.android.dls.a(kVar.getString(in.swiggy.android.foodcommons.i.undo_a11y_content_description), kVar.getString(in.swiggy.android.foodcommons.i.undo_a11y_cta_action)));
        this.q.f(new in.swiggy.android.dls.a(kVar.getString(in.swiggy.android.foodcommons.i.feedback_a11y_content_description), kVar.getString(in.swiggy.android.foodcommons.i.feedback_a11y_cta_action)));
        this.r.f(new in.swiggy.android.dls.a(kVar.getString(in.swiggy.android.foodcommons.i.close_icon_content_description), kVar.getString(in.swiggy.android.foodcommons.i.close_icon_action)));
    }
}
