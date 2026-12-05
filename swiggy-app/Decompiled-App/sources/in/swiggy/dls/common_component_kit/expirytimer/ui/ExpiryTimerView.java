package in.swiggy.dls.common_component_kit.expirytimer.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.h;
import com.facebook.appevents.iap.t;
import com.wibmo.threeds2.sdk.ui.k;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.floatingwidget.view.a;
import in.swiggy.dls.common_component_kit.databinding.b;
import in.swiggy.dls.common_component_kit.e;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lin/swiggy/dls/common_component_kit/expirytimer/ui/ExpiryTimerView;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/common_component_kit/model/ExpiryTimerDataModel;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/ExpiryTimerDataModel;", "model", "", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/ExpiryTimerDataModel;)V", "setExpiryTimerDataModel", "value", "c", "Lin/swiggy/dls/common_component_kit/model/ExpiryTimerDataModel;", "setModel", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ExpiryTimerView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f79595a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public ExpiryTimerDataModel model;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f79597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpiryTimerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (b) h.d(LayoutInflater.from(context), e.dls_ck_expiry_timer, this, true, null);
        this.f79597d = new a(26);
    }

    private final void setModel(ExpiryTimerDataModel expiryTimerDataModel) {
        k kVar = this.f79595a;
        if (kVar != null) {
            kVar.cancel();
        }
        this.model = expiryTimerDataModel;
        if (expiryTimerDataModel != null) {
            a(expiryTimerDataModel);
        }
    }

    public final void a(ExpiryTimerDataModel expiryTimerDataModel) {
        String str;
        in.swiggy.android.dls.imageloading.e eVar = expiryTimerDataModel != null ? expiryTimerDataModel.f79604a : null;
        b bVar = this.b;
        AppCompatImageView appCompatImageView = bVar.y;
        DlsTextView dlsTextView = bVar.w;
        appCompatImageView.getClass();
        String str2 = eVar != null ? eVar.f45173a : null;
        int iT = (int) t.t(14.0f, getContext());
        int iT2 = (int) t.t(14.0f, getContext());
        DoCkViewUtilsKt.gone$default(appCompatImageView, false, 1, null);
        if (str2 != null && (!StringsKt.T(str2))) {
            DoCkViewUtilsKt.visible$default(appCompatImageView, false, 1, null);
            eVar.f45174c.a(eVar.b.b(iT, iT2, eVar.f45173a), appCompatImageView, this.f79597d);
        }
        if (expiryTimerDataModel == null || (str = expiryTimerDataModel.b) == null || !(!StringsKt.T(str))) {
            dlsTextView.getClass();
            DoCkViewUtilsKt.gone$default(dlsTextView, false, 1, null);
        } else {
            dlsTextView.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView, new DoTextInfoV2(8, expiryTimerDataModel.f79606d, expiryTimerDataModel.f79607e, str));
            dlsTextView.getClass();
            DoCkViewUtilsKt.visible$default(dlsTextView, false, 1, null);
        }
        if (expiryTimerDataModel != null) {
            DoTextInfoV2 doTextInfoV2 = new DoTextInfoV2(8, expiryTimerDataModel.f79606d, expiryTimerDataModel.f79607e, "");
            DlsTextView dlsTextView2 = bVar.x;
            dlsTextView2.getClass();
            DoCkViewUtilsKt.setDoTextInfoV2(dlsTextView2, doTextInfoV2);
            long jLongValue = expiryTimerDataModel.f79605c.longValue() - System.currentTimeMillis();
            k kVar = this.f79595a;
            if (jLongValue > 0) {
                if (kVar != null) {
                    kVar.cancel();
                }
                k kVar2 = new k(jLongValue, this, expiryTimerDataModel);
                this.f79595a = kVar2;
                kVar2.start();
                return;
            }
            if (kVar != null) {
                kVar.cancel();
            }
            Function0 function0 = expiryTimerDataModel.f79609g;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.model);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f79595a;
        if (kVar != null) {
            kVar.cancel();
        }
    }

    public void setDataModel(@NotNull ExpiryTimerDataModel model) {
        model.getClass();
        setModel(model);
        a(model);
    }

    public final void setExpiryTimerDataModel(ExpiryTimerDataModel model) {
        setModel(model);
        if (model != null) {
            a(model);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public ExpiryTimerDataModel m355getDataModel() {
        return this.model;
    }
}
