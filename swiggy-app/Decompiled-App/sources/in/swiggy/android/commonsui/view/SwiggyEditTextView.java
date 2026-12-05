package in.swiggy.android.commonsui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.KeyEvent;
import com.google.android.material.textfield.TextInputEditText;
import in.swiggy.android.commonsui.view.fonts.Font;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public class SwiggyEditTextView extends TextInputEditText {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.reactivex.functions.a f32747i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyEditTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        if (isInEditMode() || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.commonsui.ui.p.SwiggyEditTextView);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_swiggyFont)) {
            Font font = Font.values()[typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_swiggyFont, Font.Regular.ordinal())];
            Context context2 = getContext();
            context2.getClass();
            setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context2, font));
        }
        if (typedArrayObtainStyledAttributes.hasValue(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_prefix)) {
            setPrefix(typedArrayObtainStyledAttributes.getString(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_prefix));
        }
        int integer = typedArrayObtainStyledAttributes.getInteger(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_android_maxLength, 0);
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(integer);
        ArrayList arrayList = new ArrayList();
        if (integer > 0) {
            arrayList.add(lengthFilter);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.commonsui.ui.p.SwiggyEditTextView_disableEmoji, true)) {
            arrayList.addAll(a0.e(new in.swiggy.android.commonsui.ui.utils.a()));
        }
        setFilters((InputFilter[]) arrayList.toArray(new InputFilter[0]));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnBackKeyListener$lambda$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setPrefix(String str) {
        setCompoundDrawables(str != null ? new p(this, str) : null, null, null, null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i2, KeyEvent keyEvent) {
        io.reactivex.functions.a aVar;
        keyEvent.getClass();
        if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4 || (aVar = this.f32747i) == null) {
            return super.onKeyPreIme(i2, keyEvent);
        }
        com.bumptech.glide.f.g(aVar);
        return true;
    }

    public final void setOnBackKeyListener(Function0<Unit> function0) {
        this.f32747i = new in.swiggy.android.commonapp.search.compose.result.overlays.m(function0, 1);
    }

    public final void setOnBackKeyListener(io.reactivex.functions.a aVar) {
        this.f32747i = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwiggyEditTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ SwiggyEditTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? androidx.appcompat.a.editTextStyle : i2);
    }
}
