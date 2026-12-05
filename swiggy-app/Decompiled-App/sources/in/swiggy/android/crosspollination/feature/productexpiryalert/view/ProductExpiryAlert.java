package in.swiggy.android.crosspollination.feature.productexpiryalert.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.crosspollination.databinding.d;
import in.swiggy.android.crosspollination.e;
import in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.ReminderAnalyticsEventHandler$ReminderType;
import in.swiggy.android.crosspollination.feature.productexpiryalert.b;
import in.swiggy.android.crosspollination.feature.productexpiryalert.datamodel.a;
import in.swiggy.android.crosspollination.feature.productexpiryalert.viewmodel.c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.json.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/crosspollination/feature/productexpiryalert/view/ProductExpiryAlert;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/crosspollination/feature/productexpiryalert/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "getDataModel", "()Lin/swiggy/android/crosspollination/feature/productexpiryalert/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/android/crosspollination/feature/productexpiryalert/datamodel/a;)V", "cross-pollination-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductExpiryAlert extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f39183a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f39184c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductExpiryAlert(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = d.F;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        d dVar = (d) z.s(layoutInflaterFrom, e.product_expiry_alert_view, this, true, null);
        dVar.getClass();
        this.f39184c = dVar;
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        setVisibility(0);
        this.f39183a = model;
        Context context = getContext();
        context.getClass();
        c cVar = new c(context, model);
        this.b = cVar;
        this.f39184c.Z(cVar);
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = model.f39182l;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar2 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29600e;
        b bVar = (b) eVar.b;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f39171h.f39164a;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar3 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) eVar.f29598c;
        String widgetId = eVar3.getWidgetId();
        String strI = eVar3.i();
        String str = (String) eVar.f29599d;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarE = eVar3.e();
        String engagementId = bVarE != null ? bVarE.getEngagementId() : null;
        String strJ = eVar2.j();
        ReminderAnalyticsEventHandler$ReminderType reminderAnalyticsEventHandler$ReminderTypeA = b.a(bVar, eVar2);
        reminderAnalyticsEventHandler$ReminderTypeA.getClass();
        String string = new kotlinx.serialization.json.z(p0.g(new Pair("engagementId", m.c(engagementId)), new Pair("Banner_type", m.c(in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b.c(reminderAnalyticsEventHandler$ReminderTypeA))))).toString();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        aVar.a(aVar.s(strJ, "impression-banner-cta", str, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(strI, widgetId)));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m278getDataModel() {
        return this.f39183a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductExpiryAlert(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductExpiryAlert(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductExpiryAlert(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ ProductExpiryAlert(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
