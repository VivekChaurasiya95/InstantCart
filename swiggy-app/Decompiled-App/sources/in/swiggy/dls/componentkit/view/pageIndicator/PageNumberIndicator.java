package in.swiggy.dls.componentkit.view.pageIndicator;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.databinding.s1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001c¢\u0006\u0004\b \u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lin/swiggy/dls/componentkit/view/pageIndicator/PageNumberIndicator;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/componentkit/view/pageIndicator/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lin/swiggy/android/dls/textview/TextColor;", "color", "", "setTextColor", "(Lin/swiggy/android/dls/textview/TextColor;)V", "currentPage", "setCurrentPage", "(I)V", "pageCount", "setTotalPageCount", "(Ljava/lang/Integer;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/view/pageIndicator/model/a;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/view/pageIndicator/model/a;)V", "Lkotlin/Function0;", "listener", "setOnNextPageListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnPreviousPageListener", "Lin/swiggy/dls/componentkit/databinding/s1;", "a", "Lkotlin/Lazy;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/s1;", CLConstants.CRED_TYPE_BINDING, "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageNumberIndicator extends LinearLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f82295g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final Lazy binding;
    public in.swiggy.dls.componentkit.view.pageIndicator.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f82298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f82299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f82300f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageNumberIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.binding = LazyKt.lazy(new Function0() { // from class: in.swiggy.dls.componentkit.view.pageIndicator.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = PageNumberIndicator.f82295g;
                return (s1) androidx.work.impl.utils.a.p(this.f82302a, PageNumberIndicator$binding$2$1.b);
            }
        });
        final int i3 = 1;
        this.f82297c = 1;
        final int i4 = 0;
        getBinding().b.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.view.pageIndicator.b
            public final /* synthetic */ PageNumberIndicator b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                PageNumberIndicator pageNumberIndicator = this.b;
                switch (i5) {
                    case 0:
                        Function0 function0 = pageNumberIndicator.f82299e;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        Function0 function1 = pageNumberIndicator.f82300f;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        getBinding().f80696c.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.view.pageIndicator.b
            public final /* synthetic */ PageNumberIndicator b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i3;
                PageNumberIndicator pageNumberIndicator = this.b;
                switch (i5) {
                    case 0:
                        Function0 function0 = pageNumberIndicator.f82299e;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    default:
                        Function0 function1 = pageNumberIndicator.f82300f;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                }
            }
        });
        setOrientation(0);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setGravity(17);
    }

    private final s1 getBinding() {
        return (s1) this.binding.getF87262a();
    }

    private final void setCurrentPage(int currentPage) {
        getBinding().f80697d.setText(String.valueOf(currentPage));
    }

    private final void setTextColor(TextColor color) {
        s1 binding = getBinding();
        binding.f80697d.setTextColor(color);
        binding.f80698e.setTextColor(color);
    }

    private final void setTotalPageCount(Integer pageCount) {
        this.f82298d = pageCount;
        getBinding().f80698e.setText(RemoteSettings.FORWARD_SLASH_STRING + pageCount);
    }

    public final void a(int i2, int i3) {
        int i4;
        int i5;
        if (i3 == 0 || (i4 = (i2 / i3) + 1) == (i5 = this.f82297c)) {
            return;
        }
        if (i4 > i5) {
            this.f82297c = i4;
            in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar = this.b;
            if (aVar != null && aVar.f82306d) {
                getBinding().f80697d.startAnimation(AnimationUtils.loadAnimation(getContext(), in.swiggy.dls.componentkit.c.slide_in_up));
            }
        } else {
            this.f82297c = i4;
            in.swiggy.dls.componentkit.view.pageIndicator.model.a aVar2 = this.b;
            if (aVar2 != null && aVar2.f82306d) {
                getBinding().f80697d.startAnimation(AnimationUtils.loadAnimation(getContext(), in.swiggy.dls.componentkit.c.slide_out_up));
            }
        }
        setCurrentPage(this.f82297c);
        b(this.f82297c, this.f82298d);
    }

    public final void b(int i2, Integer num) {
        float f2 = 1.0f;
        getBinding().f80696c.setAlpha(i2 == 1 ? 0.5f : 1.0f);
        ImageButton imageButton = getBinding().b;
        if (num != null && i2 == num.intValue()) {
            f2 = 0.5f;
        }
        imageButton.setAlpha(f2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof PageNumberIndicatorViewState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        PageNumberIndicatorViewState pageNumberIndicatorViewState = (PageNumberIndicatorViewState) parcelable;
        super.onRestoreInstanceState(pageNumberIndicatorViewState.getSuperState());
        int i2 = pageNumberIndicatorViewState.b;
        this.f82298d = i2 == -1 ? null : Integer.valueOf(i2);
        int i3 = pageNumberIndicatorViewState.f82301a;
        this.f82297c = i3;
        setCurrentPage(i3);
        b(this.f82297c, this.f82298d);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        parcelableOnSaveInstanceState.getClass();
        PageNumberIndicatorViewState pageNumberIndicatorViewState = new PageNumberIndicatorViewState(parcelableOnSaveInstanceState);
        Integer num = this.f82298d;
        pageNumberIndicatorViewState.b = num != null ? num.intValue() : -1;
        pageNumberIndicatorViewState.f82301a = this.f82297c;
        return pageNumberIndicatorViewState;
    }

    public void setDataModel(in.swiggy.dls.componentkit.view.pageIndicator.model.a model) {
        TextColor textColor;
        this.b = model;
        this.f82297c = 1;
        this.f82298d = null;
        setTotalPageCount(model != null ? Integer.valueOf(model.f82304a) : null);
        setCurrentPage(this.f82297c);
        b(this.f82297c, model != null ? Integer.valueOf(model.f82304a) : null);
        if (model == null || (textColor = model.f82308f) == null) {
            return;
        }
        setTextColor(textColor);
    }

    public final void setOnNextPageListener(@NotNull Function0<Unit> listener) {
        listener.getClass();
        this.f82299e = listener;
    }

    public final void setOnPreviousPageListener(@NotNull Function0<Unit> listener) {
        listener.getClass();
        this.f82300f = listener;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.view.pageIndicator.model.a m421getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageNumberIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageNumberIndicator(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PageNumberIndicator(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
