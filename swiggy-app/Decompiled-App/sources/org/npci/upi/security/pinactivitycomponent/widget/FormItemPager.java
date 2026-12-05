package org.npci.upi.security.pinactivitycomponent.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.l;
import androidx.core.view.x0;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.npci.upi.security.pinactivitycomponent.R;

/* JADX INFO: loaded from: classes8.dex */
public class FormItemPager extends FrameLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f90780a;
    private ArrayList<FormItemView> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f90783e;

    public FormItemPager(Context context) {
        super(context);
        this.f90780a = 3000L;
    }

    private void h() {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            this.b.get(i2).setText("");
        }
        g();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean a() {
        FormItemView.a formItemListener;
        Context context;
        int i2;
        String inputValue = this.b.get(this.f90781c).getInputValue();
        if (this.b.get(this.f90781c).getInputLength() != inputValue.length()) {
            if (!this.b.get(0).getSubtype().equals(CLConstants.CREDTYPE_DEBIT)) {
                this.b.get(0).getFormItemListener().b(this, getContext().getString(R.string.component_message));
                this.b.get(this.f90781c).requestFocus();
                return false;
            }
            int i3 = this.f90781c;
            ArrayList<FormItemView> arrayList = this.b;
            if (i3 == 0) {
                formItemListener = arrayList.get(0).getFormItemListener();
                context = getContext();
                i2 = R.string.error_message_card_no;
            } else {
                formItemListener = arrayList.get(0).getFormItemListener();
                context = getContext();
                i2 = R.string.error_message_card_validity;
            }
            formItemListener.b(this, context.getString(i2));
            return false;
        }
        int i4 = this.f90781c;
        int size = this.b.size() - 1;
        ArrayList<FormItemView> arrayList2 = this.b;
        if (i4 != size) {
            if (arrayList2.get(this.f90781c).getToggleCheckbox()) {
                return true;
            }
            this.b.get(this.f90781c).setTextEntered(true);
            return !f();
        }
        arrayList2.get(this.f90781c).requestFocus();
        for (int i5 = 0; i5 < this.b.size(); i5++) {
            boolean zEquals = this.b.get(0).getSubtype().equals(CLConstants.CREDTYPE_DEBIT);
            ArrayList<FormItemView> arrayList3 = this.b;
            if (zEquals) {
                arrayList3.get(this.f90781c).setTextEntered(true);
                return true;
            }
            if (!arrayList3.get(i5).getInputValue().equals(inputValue)) {
                h();
                this.b.get(i5).getFormItemListener().b(this, getContext().getString(R.string.info_pin_not_match));
                return false;
            }
        }
        return true;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void b() {
        setToPrevious();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean c() {
        return this.b.get(this.f90781c).c();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean d() {
        return this.b.get(this.f90781c).d();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public int e() {
        return getInputValue().length();
    }

    public boolean f() {
        if (this.f90781c >= this.b.size() - 1) {
            return false;
        }
        Button button = (Button) this.b.get(this.f90781c + 1).findViewById(R.id.form_item_button);
        button.setEnabled(false);
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.ic_visibility_blue_24px), (Drawable) null, (Drawable) null, (Drawable) null);
        button.setText(R.string.action_show);
        this.b.get(this.f90781c).setIsStateUnmasked(false);
        a((View) this.b.get(this.f90781c), true);
        a(this.b.get(this.f90781c + 1));
        int i2 = this.f90781c + 1;
        this.f90781c = i2;
        this.b.get(i2).requestFocus();
        return true;
    }

    public boolean g() {
        int i2 = this.f90781c;
        if (i2 == 0) {
            return false;
        }
        Button button = (Button) this.b.get(i2 - 1).findViewById(R.id.form_item_button);
        button.setEnabled(false);
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.ic_visibility_blue_24px), (Drawable) null, (Drawable) null, (Drawable) null);
        button.setText(R.string.action_show);
        this.b.get(this.f90781c).setIsStateUnmasked(false);
        a((View) this.b.get(this.f90781c), false);
        a(this.b.get(this.f90781c - 1));
        int i3 = this.f90781c - 1;
        this.f90781c = i3;
        this.b.get(i3).requestFocus();
        return true;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public Object getFormDataTag() {
        Object obj = this.f90783e;
        return obj == null ? this.b.get(0).getFormDataTag() : obj;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public String getInputValue() {
        if (!this.b.get(0).getSubtype().equals(CLConstants.CREDTYPE_DEBIT)) {
            return this.b.get(0).getInputValue();
        }
        String string = "";
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            if (i2 == 1 && this.b.get(0).getToggleCheckbox()) {
                string = string.concat(CLConstants.MAESTRO_NUMBER);
            } else {
                StringBuilder sbY = l.y(string);
                sbY.append(this.b.get(i2).getInputValue());
                string = sbY.toString();
            }
        }
        return string;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean getTextEntered() {
        return this.b.get(this.f90781c).getTextEntered();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean getToggleCheckBox() {
        return this.b.get(this.f90781c).getToggleCheckBox();
    }

    public void setFormDataTag(Object obj) {
        this.f90783e = obj;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void setText(String str) {
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            this.b.get(i2).setText(str);
        }
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void setTextEntered(boolean z) {
        this.b.get(this.f90781c).setTextEntered(z);
    }

    public void setToPrevious() {
        int i2 = this.f90781c;
        if (i2 == 0) {
            return;
        }
        a((View) this.b.get(i2), false);
        a(this.b.get(this.f90781c - 1));
        int i3 = this.f90781c - 1;
        this.f90781c = i3;
        this.b.get(i3).requestFocus();
    }

    public void setToggleCheckBox(boolean z) {
        this.b.get(this.f90781c).setToggleCheckBox(z);
    }

    public FormItemPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90780a = 3000L;
    }

    private void a(View view, boolean z) {
        int i2 = this.f90782d;
        if (z) {
            i2 *= -1;
        }
        view.animate().x(i2);
    }

    public FormItemPager(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f90780a = 3000L;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void a(String str) {
        this.b.get(0).getFormItemListener().b(this, str);
    }

    private void a(View view) {
        view.animate().x(b.DEFAULT_ASPECT_RATIO);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void a(String str, Drawable drawable, View.OnClickListener onClickListener, int i2, boolean z, boolean z2) {
        for (int i3 = 0; i3 < this.b.size(); i3++) {
            boolean zEquals = this.b.get(i3).getSubtype().equals(CLConstants.CREDTYPE_DEBIT);
            ArrayList<FormItemView> arrayList = this.b;
            if (zEquals) {
                arrayList.get(i3).setNonMaskedField();
                if (i3 == 0) {
                    this.b.get(i3).a(getContext().getString(R.string.maestro_card), drawable, onClickListener, i2, z, z2);
                } else if (i3 == 1) {
                    Drawable drawable2 = getContext().getDrawable(R.drawable.ic_edit_icon);
                    this.b.get(i3).setTitle(getContext().getString(R.string.card_expiry_title, this.b.get(0).getInputValue()));
                    this.b.get(i3).a(getContext().getString(R.string.edit_card_number), drawable2, onClickListener, i2, z, z2);
                }
            } else {
                arrayList.get(i3).a(str, drawable, onClickListener, i2, z, z2);
            }
        }
    }

    public void a(ArrayList<FormItemView> arrayList, FormItemView.a aVar) {
        this.b = arrayList;
        addView(arrayList.get(0));
        this.b.get(0).setFormItemListener(aVar);
        this.f90781c = 0;
        this.f90782d = getResources().getDisplayMetrics().widthPixels;
        for (int i2 = 1; i2 < this.b.size(); i2++) {
            FormItemView formItemView = this.b.get(i2);
            formItemView.setFormItemListener(aVar);
            float f2 = this.f90782d;
            WeakHashMap weakHashMap = x0.f10008a;
            formItemView.setX(f2);
            addView(formItemView);
        }
    }
}
