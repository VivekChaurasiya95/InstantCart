package in.swiggy.android.scenefloatingwidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.databinding.z;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.databinding.u;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.a;
import in.swiggy.android.tejas.feature.scenefloatingwidget.model.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/scenefloatingwidget/ScenesFloatingWidget;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/android/tejas/feature/scenefloatingwidget/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/tejas/feature/scenefloatingwidget/model/a;", "model", "", "setDataModel", "(Lin/swiggy/android/tejas/feature/scenefloatingwidget/model/a;)V", "Landroidx/databinding/ObservableBoolean;", "c", "Landroidx/databinding/ObservableBoolean;", "getVisibilityState", "()Landroidx/databinding/ObservableBoolean;", "visibilityState", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScenesFloatingWidget extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f62971a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final ObservableBoolean visibilityState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenesFloatingWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = u.x;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        u uVar = (u) z.s(layoutInflaterFrom, t.dls_ck_floating_button, this, true, null);
        uVar.getClass();
        this.f62971a = uVar;
        this.visibilityState = new ObservableBoolean(false);
    }

    @NotNull
    public final ObservableBoolean getVisibilityState() {
        return this.visibilityState;
    }

    public void setDataModel(a model) {
        ArrayList arrayListF;
        d dVar;
        CTA ctaA;
        CtaMetaInfo meta;
        ArrayList arrayListF2;
        d dVar2;
        this.b = model;
        String ctaTextColor = null;
        String strD = (model == null || (arrayListF2 = model.f()) == null || (dVar2 = (d) CollectionsKt.firstOrNull(arrayListF2)) == null) ? null : dVar2.d();
        setVisibility((strD == null || StringsKt.T(strD)) ? 8 : 0);
        u uVar = this.f62971a;
        uVar.w.setText(strD);
        if (model != null && (arrayListF = model.f()) != null && (dVar = (d) CollectionsKt.firstOrNull(arrayListF)) != null && (ctaA = dVar.a()) != null && (meta = ctaA.getMeta()) != null) {
            ctaTextColor = meta.getCtaTextColor();
        }
        uVar.w.setTextColor(e.c(ctaTextColor, "text_color_high_emphasis"));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m311getDataModel() {
        return this.b;
    }

    public /* synthetic */ ScenesFloatingWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
