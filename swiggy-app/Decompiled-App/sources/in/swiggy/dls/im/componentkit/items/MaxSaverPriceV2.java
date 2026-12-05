package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/MaxSaverPriceV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/a0;", "Lin/swiggy/dls/im/componentkit/items/b0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "model", "", "setLockedData", "(Lin/swiggy/dls/im/componentkit/items/a0;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/a0;", "setDataModel", "Lin/swiggy/dls/im/componentkit/databinding/f;", "a", "Lin/swiggy/dls/im/componentkit/databinding/f;", "getBinding", "()Lin/swiggy/dls/im/componentkit/databinding/f;", CLConstants.CRED_TYPE_BINDING, "Landroid/graphics/Paint;", "b", "Lkotlin/Lazy;", "getAvailablePaint", "()Landroid/graphics/Paint;", "availablePaint", "c", "getUnavailablePaint", "unavailablePaint", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class MaxSaverPriceV2 extends ConstraintLayout implements b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f83725e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.dls.im.componentkit.databinding.f binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy availablePaint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy unavailablePaint;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a0 f83728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxSaverPriceV2(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.im.componentkit.e.im_ck_max_saver_price_v2, this);
        int i3 = in.swiggy.dls.im.componentkit.d.max_saver_background;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i3);
        if (imageView != null) {
            i3 = in.swiggy.dls.im.componentkit.d.max_saver_lock;
            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(this, i3);
            if (imageView2 != null) {
                i3 = in.swiggy.dls.im.componentkit.d.max_saver_price;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                if (dlsTextView != null) {
                    i3 = in.swiggy.dls.im.componentkit.d.tag_line_bottom;
                    TextView textView = (TextView) com.facebook.appevents.c.u(this, i3);
                    if (textView != null) {
                        i3 = in.swiggy.dls.im.componentkit.d.tag_line_top;
                        TextView textView2 = (TextView) com.facebook.appevents.c.u(this, i3);
                        if (textView2 != null) {
                            this.binding = new in.swiggy.dls.im.componentkit.databinding.f(this, imageView, imageView2, dlsTextView, textView, textView2);
                            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
                            this.availablePaint = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.widget.stackedDiscovery.utils.b(20));
                            this.unavailablePaint = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.widget.stackedDiscovery.utils.b(21));
                            return;
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    private final Paint getAvailablePaint() {
        return (Paint) this.availablePaint.getF87262a();
    }

    private final Paint getUnavailablePaint() {
        return (Paint) this.unavailablePaint.getF87262a();
    }

    private final void setLockedData(a0 model) {
        in.swiggy.dls.im.componentkit.databinding.f fVar = this.binding;
        fVar.f83641c.setVisibility(0);
        TextView textView = fVar.f83644f;
        String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_locked_tagline_top);
        string.getClass();
        String upperCase = string.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        textView.setText(upperCase);
        fVar.f83643e.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price_v2, Integer.valueOf(model.b)));
    }

    @Override // in.swiggy.dls.im.componentkit.items.b0
    public final void b(boolean z) {
        a0 a0Var = this.f83728d;
        if (a0Var == null || !a0Var.f83756h) {
            if (!z) {
                if (a0Var != null) {
                    setLockedData(a0Var);
                    return;
                }
                return;
            }
            in.swiggy.dls.im.componentkit.databinding.f fVar = this.binding;
            fVar.f83641c.setVisibility(8);
            TextView textView = fVar.f83644f;
            String string = getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_unlocked_tagline_top);
            string.getClass();
            String upperCase = string.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            textView.setText(upperCase);
            fVar.f83643e.setText("");
        }
    }

    @NotNull
    public final in.swiggy.dls.im.componentkit.databinding.f getBinding() {
        return this.binding;
    }

    public void setDataModel(@NotNull a0 model) {
        TextStyleV2 textStyleV2;
        float dimension;
        model.getClass();
        this.f83728d = model;
        boolean z = model.f83754f;
        int i2 = model.f83750a;
        in.swiggy.dls.im.componentkit.databinding.f fVar = this.binding;
        if (z) {
            DlsTextView dlsTextView = fVar.f83642d;
            ImageView imageView = fVar.f83641c;
            if (i2 < 0 || i2 >= 1000) {
                textStyleV2 = (1000 > i2 || i2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
            } else {
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            dlsTextView.setTextStyleV2(textStyleV2);
            if (i2 < 0 || i2 >= 1000) {
                dimension = (1000 > i2 || i2 >= 10000) ? getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) : getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
            } else {
                dimension = getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            }
            int i3 = (int) dimension;
            imageView.setLayoutParams(new androidx.constraintlayout.widget.e(i3, i3));
            androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
            qVar.g(this);
            qVar.h(imageView.getId(), 3, dlsTextView.getId(), 3);
            qVar.h(imageView.getId(), 4, dlsTextView.getId(), 4);
            qVar.i(imageView.getId(), 6, 0, 6, (int) getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
            qVar.b(this);
        }
        if (model.f83753e || model.f83755g) {
            setLayerType(2, getAvailablePaint());
        } else {
            setLayerType(2, getUnavailablePaint());
        }
        if (!model.f83756h) {
            setBackgroundResource(0);
            ImageView imageView2 = fVar.b;
            imageView2.setVisibility(0);
            fVar.f83641c.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_max_saver_locked);
            DlsTextView dlsTextView2 = fVar.f83642d;
            dlsTextView2.setTextColor(TextColor.MAX_SAVER_PRIMARY);
            fVar.f83644f.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Top);
            fVar.f83643e.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_BottomSmall);
            if (i2 < 1000 || !z) {
                imageView2.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_max_saver_background_v2);
            } else {
                imageView2.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_max_saver_background_v2_small);
            }
            dlsTextView2.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, Integer.valueOf(i2)));
            b(model.f83752d);
            return;
        }
        setBackgroundResource(0);
        fVar.b.setVisibility(0);
        ImageView imageView3 = fVar.f83641c;
        imageView3.setVisibility(0);
        imageView3.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_deal_rush_tag_icon);
        TextView textView = fVar.f83644f;
        textView.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Top);
        TextView textView2 = fVar.f83643e;
        textView2.setTextAppearance(in.swiggy.dls.im.componentkit.h.TextAppearance_Swiggy_MaxSaverPrice_TagLine_Top);
        fVar.b.setImageResource(in.swiggy.dls.im.componentkit.c.im_ck_instarush_background_v2);
        DlsTextView dlsTextView3 = fVar.f83642d;
        dlsTextView3.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, Integer.valueOf(i2)));
        String str = model.f83757i;
        if (str == null || StringsKt.T(str)) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_instarush_only_till));
            textView2.setVisibility(0);
            textView2.setText(str);
        }
        int iE = androidx.core.graphics.b.e(getContext().getColor(in.swiggy.dls.im.componentkit.a.im_ck_color_instarush), 191);
        dlsTextView3.setTextColor(TextColor.PERISHABLE_DEAL_RUSH_PRIMARY);
        textView.setTextColor(iE);
        textView2.setTextColor(iE);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a0 m475getDataModel() {
        return this.f83728d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxSaverPriceV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxSaverPriceV2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ MaxSaverPriceV2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
