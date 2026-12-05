package com.google.android.material.textfield;

import android.text.Editable;
import android.text.TextUtils;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ChipTextInputComboView;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.material.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22492a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f22492a = i2;
        this.b = obj;
    }

    @Override // com.google.android.material.internal.j, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i2 = this.f22492a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                n nVar = (n) obj;
                EditText editText = nVar.f22505a.getEditText();
                if (!(editText instanceof AutoCompleteTextView)) {
                    kotlinx.io.a.s("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                } else {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
                    if (nVar.n.isTouchExplorationEnabled() && autoCompleteTextView.getKeyListener() != null && !nVar.f22506c.hasFocus()) {
                        autoCompleteTextView.dismissDropDown();
                    }
                    autoCompleteTextView.post(new com.google.common.util.concurrent.h(this, autoCompleteTextView, false, 21));
                }
                break;
            case 2:
                boolean zIsEmpty = TextUtils.isEmpty(editable);
                ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) obj;
                Chip chip = chipTextInputComboView.f22535a;
                if (!zIsEmpty) {
                    chip.setText(String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt(String.valueOf(editable)))));
                } else {
                    chip.setText(String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt("00"))));
                }
                break;
        }
    }

    @Override // com.google.android.material.internal.j, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        switch (this.f22492a) {
            case 1:
                t tVar = (t) this.b;
                tVar.f22506c.setChecked(!t.d(tVar));
                break;
        }
    }
}
