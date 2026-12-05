package org.npci.upi.security.pinactivitycomponent.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.f1;
import androidx.core.view.h1;
import androidx.core.view.x0;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.ref.WeakReference;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.npci.upi.security.pinactivitycomponent.GetCredential;
import org.npci.upi.security.pinactivitycomponent.R;

/* JADX INFO: loaded from: classes8.dex */
public class FormItemView extends LinearLayout implements org.npci.upi.security.pinactivitycomponent.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f90784a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f90787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FormItemEditText f90788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f90789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f90790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f90791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private LinearLayout f90792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f90793k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ProgressBar f90794l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f90795m;
    private String n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private RelativeLayout t;
    private TextView u;
    private TextView v;
    private Context w;
    private int x;
    private boolean y;
    private String z;

    public interface a {
        void a(int i2, String str);

        void b(int i2);

        void b(View view, String str);
    }

    public FormItemView(Context context, Context context2) {
        super(context);
        this.f90784a = false;
        this.n = "";
        this.o = false;
        this.p = false;
        this.q = false;
        this.x = 0;
        this.y = true;
        a(context, (AttributeSet) null);
        this.w = context2;
    }

    public void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FormItemView);
        if (typedArrayObtainStyledAttributes != null) {
            this.b = typedArrayObtainStyledAttributes.getString(R.styleable.FormItemView_formTitle);
            this.f90785c = typedArrayObtainStyledAttributes.getString(R.styleable.FormItemView_formValidationError);
            this.f90786d = typedArrayObtainStyledAttributes.getInteger(R.styleable.FormItemView_formInputLength, 6);
            this.r = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FormItemView_formActionOnTop, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        View.inflate(context, R.layout.layout_form_item, this);
        this.t = (RelativeLayout) findViewById(R.id.form_item_root);
        this.f90792j = (LinearLayout) findViewById(R.id.form_item_action_bar);
        this.f90787e = (TextView) findViewById(R.id.form_item_title);
        this.f90788f = (FormItemEditText) findViewById(R.id.form_item_input);
        this.f90793k = (Button) findViewById(R.id.form_item_button);
        this.f90794l = (ProgressBar) findViewById(R.id.form_item_progress);
        this.f90795m = (ImageView) findViewById(R.id.form_item_image);
        this.f90788f.setInputType(0);
        this.u = (TextView) findViewById(R.id.educational_info);
        this.v = (TextView) findViewById(R.id.forgot_upi);
        this.f90793k.setTextColor(getResources().getColor(R.color.npci_key_digit_color_alpha));
        setTitle(this.b);
        setInputLength(this.f90786d);
        this.f90788f.addTextChangedListener(new TextWatcher() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                FormItemView.this.x = editable.length();
                if (FormItemView.this.f90784a) {
                    if (editable.length() != 0) {
                        FormItemView.this.f90793k.setEnabled(true);
                        FormItemView.this.f90793k.setTextColor(FormItemView.this.getResources().getColor(R.color.npci_key_digit_color));
                    }
                    FormItemView.this.n = editable.toString();
                    return;
                }
                if (FormItemView.this.o) {
                    int length = editable.length();
                    FormItemView formItemView = FormItemView.this;
                    if (length == 0) {
                        if (formItemView.y) {
                            FormItemView.this.f90793k.setCompoundDrawablesWithIntrinsicBounds(FormItemView.this.getResources().getDrawable(R.drawable.ic_visibility_off_blue_24px), (Drawable) null, (Drawable) null, (Drawable) null);
                        }
                        FormItemView.this.f90793k.setEnabled(false);
                        FormItemView.this.f90793k.setTextColor(FormItemView.this.getResources().getColor(R.color.npci_key_digit_color_alpha));
                    } else {
                        if (formItemView.y) {
                            FormItemView.this.f90793k.setCompoundDrawablesWithIntrinsicBounds(FormItemView.this.getResources().getDrawable(R.drawable.ic_visibility_off), (Drawable) null, (Drawable) null, (Drawable) null);
                        }
                        FormItemView.this.f90793k.setTextColor(FormItemView.this.getResources().getColor(R.color.npci_key_digit_color));
                        FormItemView.this.f90793k.setEnabled(true);
                    }
                    FormItemView.this.n = editable.toString();
                    return;
                }
                int length2 = editable.length();
                FormItemView formItemView2 = FormItemView.this;
                if (length2 == 0) {
                    if (formItemView2.y) {
                        FormItemView.this.f90793k.setCompoundDrawablesWithIntrinsicBounds(FormItemView.this.getResources().getDrawable(R.drawable.ic_visibility_blue_24px), (Drawable) null, (Drawable) null, (Drawable) null);
                    }
                    FormItemView.this.f90793k.setEnabled(false);
                    FormItemView.this.f90793k.setTextColor(FormItemView.this.getResources().getColor(R.color.npci_key_digit_color_alpha));
                    FormItemView.this.n = "";
                    return;
                }
                if (formItemView2.y) {
                    FormItemView.this.f90793k.setCompoundDrawablesWithIntrinsicBounds(FormItemView.this.getResources().getDrawable(R.drawable.ic_visibility_on), (Drawable) null, (Drawable) null, (Drawable) null);
                }
                FormItemView.this.f90793k.setTextColor(FormItemView.this.getResources().getColor(R.color.npci_key_digit_color));
                FormItemView.this.f90793k.setEnabled(true);
                if (FormItemView.this.n.length() > editable.length()) {
                    FormItemView formItemView3 = FormItemView.this;
                    formItemView3.n = formItemView3.n.substring(0, FormItemView.this.n.length() - 1);
                    return;
                }
                char cCharAt = editable.toString().charAt(editable.length() - 1);
                FormItemView formItemView4 = FormItemView.this;
                if (cCharAt == 9679) {
                    formItemView4.f90788f.setSelection(editable.length());
                    return;
                }
                formItemView4.n = formItemView4.n.concat("" + cCharAt);
                FormItemView.this.f90788f.setText(FormItemView.this.n.replaceAll(CLConstants.DOT_SALT_DELIMETER, "●"));
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (charSequence.length() > 0 && !FormItemView.this.getSubtype().equals(CLConstants.CREDTYPE_DEBIT)) {
                    FormItemView.this.f90793k.setVisibility(8);
                }
                if (FormItemView.this.f90789g == null || FormItemView.this.f90788f.getText() == null || FormItemView.this.f90788f.getText().length() < FormItemView.this.f90786d) {
                    return;
                }
                FormItemView.this.f90789g.a(FormItemView.this.f90790h, FormItemView.this.f90788f.getText().toString());
            }
        });
        this.f90788f.setOnTouchListener(new View.OnTouchListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (FormItemView.this.f90789g == null || motionEvent.getAction() != 1) {
                    return false;
                }
                FormItemView.this.f90789g.b(FormItemView.this.f90790h);
                return false;
            }
        });
        setActionBarPositionTop(this.r);
        this.v.setOnClickListener(new View.OnClickListener() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((GetCredential) FormItemView.this.w).getCredBlockBuilder().g().c().send(3, com.airbnb.lottie.compose.a.b("action", "FORGOT_UPI_PIN"));
                ((GetCredential) FormItemView.this.w).finish();
            }
        });
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean c() {
        if (this.o) {
            this.o = false;
            this.f90788f.setText(this.n.replaceAll(CLConstants.DOT_SALT_DELIMETER, "●"));
        } else {
            this.o = true;
            setText(this.n);
        }
        return this.o;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean d() {
        this.p = !this.p;
        return this.p;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public int e() {
        return this.x;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public Object getFormDataTag() {
        return this.f90791i;
    }

    public FormItemEditText getFormInputView() {
        return this.f90788f;
    }

    public a getFormItemListener() {
        return this.f90789g;
    }

    public int getInputLength() {
        return this.f90786d;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public String getInputValue() {
        return (this.f90784a || this.o) ? this.f90788f.getText().toString() : this.n;
    }

    public String getSubType() {
        return this.z;
    }

    public String getSubtype() {
        return this.z;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean getTextEntered() {
        return this.q;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean getToggleCheckBox() {
        return this.p;
    }

    public boolean getToggleCheckbox() {
        return this.p;
    }

    public void setActionBarPositionTop(boolean z) {
        this.s = z;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f90792j.getLayoutParams();
        if (this.s) {
            layoutParams.addRule(10);
            layoutParams.addRule(8, 0);
        } else {
            layoutParams.addRule(10, 0);
            layoutParams.addRule(8, R.id.form_item_input);
        }
        this.f90792j.setLayoutParams(layoutParams);
    }

    public void setEducationalText(String str) {
        boolean zEquals = this.z.equals(CLConstants.CREDTYPE_MPIN);
        TextView textView = this.u;
        if (!zEquals) {
            textView.setText(str);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_info, 0, 0, 0);
        this.u.setText(str);
        this.u.setTextSize(15.0f);
        this.u.setTextColor(getResources().getColor(R.color.npci_text_primary_dark));
        this.u.setBackgroundResource(R.drawable.rounded_corner);
    }

    public void setForgotUpi(Boolean bool) {
        this.v.setVisibility(bool.booleanValue() ? 0 : 8);
    }

    public void setFormDataTag(Object obj) {
        this.f90791i = obj;
    }

    public void setFormItemListener(a aVar) {
        this.f90789g = aVar;
    }

    public void setFormItemTag(int i2) {
        this.f90790h = i2;
    }

    public void setInputLength(int i2) {
        this.f90788f.setMaxLength(i2);
        this.f90786d = i2;
    }

    public void setIsStateUnmasked(boolean z) {
        this.o = z;
    }

    public void setNonMaskedField() {
        this.f90784a = true;
    }

    public void setSubtype(String str) {
        this.z = str;
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void setText(String str) {
        this.f90788f.setText(str);
        this.f90788f.setSelection(str.length());
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void setTextEntered(boolean z) {
        this.q = z;
    }

    public void setTitle(String str) {
        this.f90787e.setText(str);
        this.b = str;
    }

    public void setToggleCheckBox(boolean z) {
        this.p = z;
    }

    public void setToggleCheckbox(Boolean bool) {
        this.p = bool.booleanValue();
    }

    public FormItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90784a = false;
        this.n = "";
        this.o = false;
        this.p = false;
        this.q = false;
        this.x = 0;
        this.y = true;
        a(context, attributeSet);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void b() {
    }

    public void a(Drawable drawable, boolean z) {
        if (drawable != null) {
            this.f90795m.setImageDrawable(drawable);
        }
        a(this.f90795m, z);
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void a(String str) {
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public void a(String str, Drawable drawable, View.OnClickListener onClickListener, int i2, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str)) {
            this.f90793k.setText(str);
        }
        if (str.equals(getResources().getString(R.string.action_resend_bank_otp)) || str.equals(getContext().getString(R.string.maestro_card)) || str.equals(getResources().getString(R.string.edit_card_number))) {
            this.f90793k.setTextColor(getResources().getColor(R.color.npci_key_digit_color));
            this.y = false;
        }
        Button button = this.f90793k;
        Drawable drawable2 = i2 == 0 ? drawable : null;
        Drawable drawable3 = i2 == 1 ? drawable : null;
        Drawable drawable4 = i2 == 2 ? drawable : null;
        if (i2 != 3) {
            drawable = null;
        }
        button.setCompoundDrawablesWithIntrinsicBounds(drawable2, drawable3, drawable4, drawable);
        this.f90793k.setOnClickListener(onClickListener);
        this.f90793k.setEnabled(z2);
        a(this.f90793k, z);
    }

    public void a(String str, View.OnClickListener onClickListener, boolean z, boolean z2) {
        this.f90793k.setTextColor(getResources().getColor(R.color.npci_key_digit_color));
        if (!TextUtils.isEmpty(str)) {
            this.f90793k.setText(str);
        }
        a(this.f90793k, z);
        this.f90793k.setEnabled(z2);
        this.f90793k.setOnClickListener(onClickListener);
    }

    public void a(boolean z) {
        f1 f1VarA = a(this.f90794l, z);
        f1VarA.d(new AccelerateDecelerateInterpolator());
        f1VarA.f();
    }

    @Override // org.npci.upi.security.pinactivitycomponent.widget.a
    public boolean a() {
        this.f90788f.requestFocus();
        return true;
    }

    public f1 a(View view, final boolean z) {
        f1 f1VarC = x0.c(view);
        WeakReference weakReference = f1VarC.f9906a;
        float f2 = b.DEFAULT_ASPECT_RATIO;
        float f3 = z ? 1.0f : 0.0f;
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.animate().scaleY(f3);
        }
        if (z) {
            f2 = 1.0f;
        }
        View view3 = (View) weakReference.get();
        if (view3 != null) {
            view3.animate().scaleX(f2);
        }
        f1VarC.d(new AccelerateInterpolator());
        f1VarC.e(new h1() { // from class: org.npci.upi.security.pinactivitycomponent.widget.FormItemView.4
            @Override // androidx.core.view.g1
            public void onAnimationEnd(View view4) {
                view4.setVisibility(z ? 0 : 8);
            }
        });
        f1VarC.a(z ? 1.0f : 0.5f);
        return f1VarC;
    }
}
