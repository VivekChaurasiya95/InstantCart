package in.swiggy.android.commonsui.view.otp;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinePinField f32866a;

    public b(LinePinField linePinField) {
        this.f32866a = linePinField;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        Editable text;
        view.getClass();
        keyEvent.getClass();
        if (i2 == 67 && keyEvent.getAction() == 0) {
            LinePinField linePinField = this.f32866a;
            if (linePinField.getText() != null) {
                try {
                    Editable text2 = linePinField.getText();
                    int length = text2 != null ? text2.length() : 0;
                    if (linePinField.getCurrentTouchPosition() != null) {
                        linePinField.f();
                        Editable text3 = linePinField.getText();
                        if (text3 != null) {
                            Integer currentTouchPosition = linePinField.getCurrentTouchPosition();
                            int iIntValue = currentTouchPosition != null ? currentTouchPosition.intValue() : -1;
                            Integer currentTouchPosition2 = linePinField.getCurrentTouchPosition();
                            text3.delete(iIntValue, (currentTouchPosition2 != null ? currentTouchPosition2.intValue() : -1) + 1);
                        }
                        if (linePinField.getCurrentTouchPosition() != null) {
                            Integer currentTouchPosition3 = linePinField.getCurrentTouchPosition();
                            currentTouchPosition3.getClass();
                            if (currentTouchPosition3.intValue() < 0) {
                                linePinField.setCurrentTouchPosition(null);
                            }
                        }
                        Integer currentTouchPosition4 = linePinField.getCurrentTouchPosition();
                        if (currentTouchPosition4 != null) {
                            length = currentTouchPosition4.intValue();
                        }
                        linePinField.setSelection(length);
                        return true;
                    }
                    if (linePinField.getText() != null && (text = linePinField.getText()) != null && text.length() > 0) {
                        linePinField.f();
                        Editable text4 = linePinField.getText();
                        if (text4 != null) {
                            text4.delete(length - 1, length);
                        }
                        Editable text5 = linePinField.getText();
                        linePinField.setSelection(text5 != null ? text5.length() : 0);
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
