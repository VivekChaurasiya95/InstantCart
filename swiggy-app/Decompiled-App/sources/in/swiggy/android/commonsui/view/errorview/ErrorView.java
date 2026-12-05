package in.swiggy.android.commonsui.view.errorview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.commonsui.ui.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ErrorView extends ConstraintLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f32801i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f32802a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f32803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f32805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f32806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f32807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f32808h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context) {
        super(context);
        context.getClass();
        this.f32802a = "";
        this.b = "";
        this.f32803c = "";
        this.f32804d = h.dash_generic_error_illustration;
        final int i2 = 0;
        this.f32805e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                ErrorView errorView = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i5 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i6 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i7 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i3 = 1;
        this.f32806f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ErrorView errorView = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i6 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i7 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i4 = 2;
        this.f32807g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                ErrorView errorView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i7 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i5 = 3;
        this.f32808h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        l(null);
    }

    @NotNull
    public final TextView getAction() {
        Object f87262a = this.f32808h.getF87262a();
        f87262a.getClass();
        return (TextView) f87262a;
    }

    public final String getActionText() {
        return this.f32803c;
    }

    public final String getDescriptionText() {
        return this.b;
    }

    @NotNull
    public final TextView getErrorDescription() {
        Object f87262a = this.f32807g.getF87262a();
        f87262a.getClass();
        return (TextView) f87262a;
    }

    public final int getErrorImageDrawableId() {
        return this.f32804d;
    }

    @NotNull
    public final TextView getErrorTitle() {
        Object f87262a = this.f32806f.getF87262a();
        f87262a.getClass();
        return (TextView) f87262a;
    }

    @NotNull
    public final ImageView getIllustration() {
        Object f87262a = this.f32805e.getF87262a();
        f87262a.getClass();
        return (ImageView) f87262a;
    }

    public final String getTitleText() {
        return this.f32802a;
    }

    public final void l(AttributeSet attributeSet) {
        LayoutInflater.from(getContext()).inflate(l.error_view, (ViewGroup) this, true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.ErrorView);
            typedArrayObtainStyledAttributes.getClass();
            setTitle(typedArrayObtainStyledAttributes.getString(p.ErrorView_title));
            setDescription(typedArrayObtainStyledAttributes.getString(p.ErrorView_description));
            setActionButtonText(typedArrayObtainStyledAttributes.getString(p.ErrorView_actionButtonText));
            typedArrayObtainStyledAttributes.getInt(p.ErrorView_drawable, h.dash_generic_error_illustration);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setActionButtonText(String str) {
        getAction().setText(str);
    }

    public final void setActionClickListener(@NotNull Function0<Unit> function0) {
        function0.getClass();
        getAction().setOnClickListener(new a(0, function0));
    }

    public final void setActionText(String str) {
        this.f32803c = str;
    }

    public final void setDescription(String str) {
        getErrorDescription().setText(str);
    }

    public final void setDescriptionText(String str) {
        this.b = str;
    }

    public final void setErrorImageDrawableId(int i2) {
        this.f32804d = i2;
    }

    public final void setErrorType(int i2) {
        if (i2 == 0) {
            setTitle(getContext().getString(n.connection_error_title));
            setDescription(getContext().getString(n.network_not_available_message));
        } else if (i2 == 1 || i2 == 4) {
            setTitle(getContext().getString(n.we_ll_be_back_shortly));
            setDescription(getContext().getString(n.ovens_loaded_with_bake));
        } else {
            setTitle(getContext().getString(n.misc_error_title));
            setDescription(getContext().getString(n.misc_error_message));
        }
        setActionButtonText(getContext().getString(n.retry));
    }

    public final void setTitle(String str) {
        getErrorTitle().setText(str);
    }

    public final void setTitleText(String str) {
        this.f32802a = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f32802a = "";
        this.b = "";
        this.f32803c = "";
        this.f32804d = h.dash_generic_error_illustration;
        final int i2 = 0;
        this.f32805e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i2;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i3 = 1;
        this.f32806f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i4 = 2;
        this.f32807g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i5 = 3;
        this.f32808h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        l(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32802a = "";
        this.b = "";
        this.f32803c = "";
        this.f32804d = h.dash_generic_error_illustration;
        final int i3 = 0;
        this.f32805e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i3;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i4 = 1;
        this.f32806f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i4;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i5 = 2;
        this.f32807g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                ErrorView errorView = this.b;
                switch (i6) {
                    case 0:
                        int i7 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i8 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        final int i6 = 3;
        this.f32808h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.view.errorview.b
            public final /* synthetic */ ErrorView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                ErrorView errorView = this.b;
                switch (i7) {
                    case 0:
                        int i8 = ErrorView.f32801i;
                        return (ImageView) errorView.findViewById(j.illustration);
                    case 1:
                        int i9 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_title);
                    case 2:
                        int i10 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.error_description);
                    default:
                        int i11 = ErrorView.f32801i;
                        return (TextView) errorView.findViewById(j.action);
                }
            }
        });
        l(attributeSet);
    }
}
