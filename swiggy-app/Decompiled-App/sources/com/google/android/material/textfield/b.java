package com.google.android.material.textfield;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.core.view.x0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22480a;
    public final /* synthetic */ o b;

    public /* synthetic */ b(o oVar, int i2) {
        this.f22480a = i2;
        this.b = oVar;
    }

    @Override // com.google.android.material.textfield.y
    public final void a(TextInputLayout textInputLayout) {
        int i2 = this.f22480a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) oVar;
                u uVar = gVar.f22485d;
                EditText editText = textInputLayout.getEditText();
                textInputLayout.setEndIconVisible(editText.hasFocus() && editText.getText().length() > 0);
                textInputLayout.setEndIconCheckable(false);
                editText.setOnFocusChangeListener(gVar.f22486e);
                editText.removeTextChangedListener(uVar);
                editText.addTextChangedListener(uVar);
                break;
            case 1:
                EditText editText2 = textInputLayout.getEditText();
                if (!(editText2 instanceof AutoCompleteTextView)) {
                    kotlinx.io.a.s("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
                } else {
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText2;
                    n nVar = (n) oVar;
                    j jVar = nVar.f22495d;
                    TextInputLayout textInputLayout2 = nVar.f22505a;
                    int boxBackgroundMode = textInputLayout2.getBoxBackgroundMode();
                    if (boxBackgroundMode == 2) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(nVar.f22504m);
                    } else if (boxBackgroundMode == 1) {
                        autoCompleteTextView.setDropDownBackgroundDrawable(nVar.f22503l);
                    }
                    if (autoCompleteTextView.getKeyListener() == null) {
                        int boxBackgroundMode2 = textInputLayout2.getBoxBackgroundMode();
                        com.google.android.material.shape.i boxBackground = textInputLayout2.getBoxBackground();
                        int iY = kotlin.jvm.internal.u.y(autoCompleteTextView, com.google.android.material.b.colorControlHighlight);
                        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
                        if (boxBackgroundMode2 == 2) {
                            int iY2 = kotlin.jvm.internal.u.y(autoCompleteTextView, com.google.android.material.b.colorSurface);
                            com.google.android.material.shape.i iVar = new com.google.android.material.shape.i(boxBackground.f22313a.f22301a);
                            int iN = kotlin.jvm.internal.u.N(0.1f, iY, iY2);
                            iVar.l(new ColorStateList(iArr, new int[]{iN, 0}));
                            iVar.setTint(iY2);
                            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iN, iY2});
                            com.google.android.material.shape.i iVar2 = new com.google.android.material.shape.i(boxBackground.f22313a.f22301a);
                            iVar2.setTint(-1);
                            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, iVar, iVar2), boxBackground});
                            WeakHashMap weakHashMap = x0.f10008a;
                            autoCompleteTextView.setBackground(layerDrawable);
                        } else if (boxBackgroundMode2 == 1) {
                            int boxBackgroundColor = textInputLayout2.getBoxBackgroundColor();
                            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{kotlin.jvm.internal.u.N(0.1f, iY, boxBackgroundColor), boxBackgroundColor}), boxBackground, boxBackground);
                            WeakHashMap weakHashMap2 = x0.f10008a;
                            autoCompleteTextView.setBackground(rippleDrawable);
                        }
                    }
                    autoCompleteTextView.setOnTouchListener(new l(nVar, autoCompleteTextView));
                    autoCompleteTextView.setOnFocusChangeListener(nVar.f22496e);
                    autoCompleteTextView.setOnDismissListener(new m(nVar));
                    autoCompleteTextView.setThreshold(0);
                    autoCompleteTextView.removeTextChangedListener(jVar);
                    autoCompleteTextView.addTextChangedListener(jVar);
                    textInputLayout.setEndIconCheckable(true);
                    textInputLayout.setErrorIconDrawable((Drawable) null);
                    if (autoCompleteTextView.getKeyListener() == null) {
                        CheckableImageButton checkableImageButton = nVar.f22506c;
                        WeakHashMap weakHashMap3 = x0.f10008a;
                        checkableImageButton.setImportantForAccessibility(2);
                    }
                    textInputLayout.setTextInputAccessibilityDelegate(nVar.f22497f);
                    textInputLayout.setEndIconVisible(true);
                }
                break;
            default:
                EditText editText3 = textInputLayout.getEditText();
                textInputLayout.setEndIconVisible(true);
                textInputLayout.setEndIconCheckable(true);
                t tVar = (t) oVar;
                tVar.f22506c.setChecked(!t.d(tVar));
                j jVar2 = tVar.f22527d;
                editText3.removeTextChangedListener(jVar2);
                editText3.addTextChangedListener(jVar2);
                break;
        }
    }
}
