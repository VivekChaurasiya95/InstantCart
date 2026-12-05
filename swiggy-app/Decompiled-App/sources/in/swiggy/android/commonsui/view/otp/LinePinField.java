package in.swiggy.android.commonsui.view.otp;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import in.swiggy.android.commonsui.ui.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class LinePinField extends c {
    public static final /* synthetic */ int K = 0;
    public final float E;
    public float F;
    public float G;
    public boolean H;
    public int I;
    public final Lazy J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinePinField(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        c.e(5.0f);
        c.e(2.0f);
        if (attributeSet != null) {
            int i3 = 0;
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, p.LinePinField, 0, 0);
            typedArrayObtainStyledAttributes.getClass();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            try {
                this.E = typedArrayObtainStyledAttributes.getDimension(p.LinePinField_bottomTextPaddingDp, this.E);
                ref$IntRef.f87427a = typedArrayObtainStyledAttributes.getInt(p.LinePinField_otpFieldType, OTP_FIELD_TYPE.LINE.getValue());
                typedArrayObtainStyledAttributes.recycle();
                setOnTouchListener(new a(this, i3));
                setOnKeyListener(new b(this));
                post(new in.swiggy.android.commonsui.bindingadapters.b(6, this, ref$IntRef));
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.I = OTP_FIELD_TYPE.LINE.getValue();
        this.J = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 27));
    }

    private final in.swiggy.android.commonsui.view.otp.drawoptions.b getDrawField() {
        return (in.swiggy.android.commonsui.view.otp.drawoptions.b) this.J.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Paint fieldPaint;
        Integer currentTouchPosition;
        Character chF;
        CharSequence transformation;
        Integer currentTouchPosition2;
        canvas.getClass();
        if (this.H) {
            int numberOfFields = getNumberOfFields();
            for (int i2 = 0; i2 < numberOfFields; i2++) {
                in.swiggy.android.commonsui.view.otp.drawoptions.b drawField = getDrawField();
                if (drawField == null) {
                    return;
                }
                in.swiggy.android.commonsui.view.otp.coordinates.a aVarA = drawField.a(i2);
                if (hasFocus()) {
                    Editable text = getText();
                    if (i2 != (text != null ? text.length() : 0)) {
                        if (getCurrentTouchPosition() == null) {
                        }
                        if (getSelectAll() == null) {
                            fieldPaint = getFieldPaint();
                        } else {
                            fieldPaint = getFieldPaint();
                        }
                    } else if (getCurrentTouchPosition() != null) {
                        fieldPaint = getHighlightPaint();
                    } else {
                        fieldPaint = getHighlightPaint();
                    }
                } else if (getCurrentTouchPosition() == null && (currentTouchPosition = getCurrentTouchPosition()) != null && i2 == currentTouchPosition.intValue()) {
                    if (getCurrentTouchPosition() != null || ((currentTouchPosition2 = getCurrentTouchPosition()) != null && i2 == currentTouchPosition2.intValue())) {
                        fieldPaint = getHighlightPaint();
                    } else {
                        fieldPaint = (getSelectAll() == null || !getSelectAll().get()) ? getFieldPaint() : getHighlightPaint();
                    }
                } else if (getSelectAll() == null && getSelectAll().get()) {
                    fieldPaint = getHighlightPaint();
                } else {
                    fieldPaint = getFieldPaint();
                }
                getDrawField().b(canvas, fieldPaint, aVarA);
                TransformationMethod transformationMethod = getTransformationMethod();
                String strValueOf = null;
                if (transformationMethod == null || (transformation = transformationMethod.getTransformation(getText(), this)) == null || (chF = b0.F(i2, transformation)) == null) {
                    Editable text2 = getText();
                    chF = text2 != null ? b0.F(i2, text2) : null;
                }
                in.swiggy.android.commonsui.view.otp.drawoptions.b drawField2 = getDrawField();
                if (chF != null) {
                    strValueOf = String.valueOf(chF.charValue());
                }
                drawField2.c(canvas, strValueOf, getTextPaint(), aVarA);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinePinField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ LinePinField(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i3 & 4) != 0 ? androidx.appcompat.a.editTextStyle : i2);
    }
}
