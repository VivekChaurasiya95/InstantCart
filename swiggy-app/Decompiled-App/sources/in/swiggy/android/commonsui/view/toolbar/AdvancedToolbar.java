package in.swiggy.android.commonsui.view.toolbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m2;
import androidx.databinding.h;
import androidx.databinding.z;
import in.swiggy.android.commonsui.ui.databinding.n;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.ui.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class AdvancedToolbar extends Toolbar {
    public static final /* synthetic */ int V = 0;
    public final n U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        z zVarD = h.d(LayoutInflater.from(context), l.toolbar_advanced, this, true, null);
        zVarD.getClass();
        this.U = (n) zVarD;
        setNavigationIcon((Drawable) null);
        d();
        m2 m2Var = this.t;
        m2Var.f760h = false;
        m2Var.f757e = 0;
        m2Var.f754a = 0;
        m2Var.f758f = 0;
        m2Var.b = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.AdvancedToolbar);
            typedArrayObtainStyledAttributes.getClass();
            if (typedArrayObtainStyledAttributes.hasValue(p.AdvancedToolbar_toolbarNavigationIconAppearance)) {
                setNavigationUpButtonIconAppearance(typedArrayObtainStyledAttributes.getResourceId(p.AdvancedToolbar_toolbarNavigationIconAppearance, o.DefaultBackButtonIconAppearance));
            } else if (typedArrayObtainStyledAttributes.hasValue(p.AdvancedToolbar_toolbarTrailingIconAppearance)) {
                setTrailingButtonIconAppearance(typedArrayObtainStyledAttributes.getResourceId(p.AdvancedToolbar_toolbarTrailingIconAppearance, o.TrackingNavigationAppearance));
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(@NotNull View.OnClickListener onClickListener) {
        onClickListener.getClass();
        n nVar = this.U;
        if (nVar != null) {
            nVar.w.setOnClickListener(onClickListener);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setNavigationUpButtonIconAppearance(int i2) {
        n nVar = this.U;
        if (nVar == null) {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
        nVar.w.setTextAppearance(getContext(), i2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, p.IconTextView);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(p.IconTextView_fontIcon)) {
            int integer = typedArrayObtainStyledAttributes.getInteger(p.IconTextView_fontIcon, 11);
            if (nVar == null) {
                Intrinsics.l("toolbarBinding");
                throw null;
            }
            nVar.w.setFontIcon(integer);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
        n nVar = this.U;
        if (nVar == null) {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
        nVar.x.setVisibility(0);
        if (nVar != null) {
            nVar.x.setText(charSequence);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setSubtitleClickAction(@NotNull Function0<Unit> function0) {
        function0.getClass();
        n nVar = this.U;
        if (nVar != null) {
            nVar.x.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(3, function0));
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitleTextColor(int i2) {
        n nVar = this.U;
        if (nVar != null) {
            nVar.x.setTextColor(i2);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setTextGravity(int i2) {
        n nVar = this.U;
        if (nVar == null) {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
        nVar.y.setGravity(i2);
        if (nVar != null) {
            nVar.x.setGravity(i2);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
        n nVar = this.U;
        if (nVar != null) {
            nVar.y.setText(charSequence);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setTitleClickAction(@NotNull Function0<Unit> function0) {
        function0.getClass();
        n nVar = this.U;
        if (nVar != null) {
            nVar.y.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(2, function0));
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setTitleCopyable(boolean z) {
        n nVar = this.U;
        if (nVar != null) {
            nVar.y.setTextIsSelectable(z);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    public final void setTrailingButtonIconAppearance(int i2) {
        n nVar = this.U;
        if (nVar == null) {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
        nVar.z.setVisibility(0);
        if (nVar == null) {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
        nVar.z.setTextAppearance(getContext(), i2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i2, p.IconTextView);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(p.IconTextView_fontIcon)) {
            int integer = typedArrayObtainStyledAttributes.getInteger(p.IconTextView_fontIcon, 32);
            if (nVar == null) {
                Intrinsics.l("toolbarBinding");
                throw null;
            }
            nVar.z.setFontIcon(integer);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTrailingOnClickListener(@NotNull View.OnClickListener onClickListener) {
        onClickListener.getClass();
        n nVar = this.U;
        if (nVar != null) {
            nVar.z.setOnClickListener(onClickListener);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(int i2) {
        super.setNavigationIcon((Drawable) null);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(int i2) {
        n nVar = this.U;
        if (nVar != null) {
            nVar.y.setText(i2);
        } else {
            Intrinsics.l("toolbarBinding");
            throw null;
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(int i2) {
        String string = getResources().getString(i2);
        string.getClass();
        setSubtitle(string);
    }
}
