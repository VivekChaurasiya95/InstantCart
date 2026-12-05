package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.newrelic.agent.android.util.Streams;

/* JADX INFO: loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements a0, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f408a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f419m;
    public final Drawable n;
    public final boolean o;
    public LayoutInflater p;
    public boolean q;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(getContext(), attributeSet, androidx.appcompat.j.MenuView, i2);
        this.f416j = zVarJ.t(androidx.appcompat.j.MenuView_android_itemBackground);
        int i3 = androidx.appcompat.j.MenuView_android_itemTextAppearance;
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        this.f417k = typedArray.getResourceId(i3, -1);
        this.f419m = typedArray.getBoolean(androidx.appcompat.j.MenuView_preserveIconSpacing, false);
        this.f418l = context;
        this.n = zVarJ.t(androidx.appcompat.j.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, androidx.appcompat.a.dropDownListViewStyle, 0);
        this.o = typedArrayObtainStyledAttributes.hasValue(0);
        zVarJ.K();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.p == null) {
            this.p = LayoutInflater.from(getContext());
        }
        return this.p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f413g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f414h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f414h.getLayoutParams();
        rect.top = this.f414h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // androidx.appcompat.view.menu.a0
    public final void c(p pVar) {
        boolean z;
        int i2;
        String string;
        boolean z2;
        this.f408a = pVar;
        boolean zIsVisible = pVar.isVisible();
        n nVar = pVar.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(pVar.f494e);
        setCheckable(pVar.isCheckable());
        if (nVar.p()) {
            if ((nVar.o() ? pVar.f499j : pVar.f497h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        nVar.o();
        if (z) {
            p pVar2 = this.f408a;
            n nVar2 = pVar2.n;
            if (nVar2.p()) {
                if ((nVar2.o() ? pVar2.f499j : pVar2.f497h) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            i2 = z2 ? 0 : 8;
        }
        if (i2 == 0) {
            TextView textView = this.f412f;
            p pVar3 = this.f408a;
            n nVar3 = pVar3.n;
            Context context = nVar3.f477a;
            char c2 = nVar3.o() ? pVar3.f499j : pVar3.f497h;
            if (c2 == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(androidx.appcompat.h.abc_prepend_shortcut_label));
                }
                int i3 = nVar3.o() ? pVar3.f500k : pVar3.f498i;
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_meta_shortcut_label), i3, Streams.DEFAULT_BUFFER_SIZE);
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_ctrl_shortcut_label), i3, 4096);
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_alt_shortcut_label), i3, 2);
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_shift_shortcut_label), i3, 1);
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_sym_shortcut_label), i3, 4);
                p.c(sb, resources.getString(androidx.appcompat.h.abc_menu_function_shortcut_label), i3, 8);
                if (c2 == '\b') {
                    sb.append(resources.getString(androidx.appcompat.h.abc_menu_delete_shortcut_label));
                } else if (c2 == '\n') {
                    sb.append(resources.getString(androidx.appcompat.h.abc_menu_enter_shortcut_label));
                } else if (c2 != ' ') {
                    sb.append(c2);
                } else {
                    sb.append(resources.getString(androidx.appcompat.h.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f412f.getVisibility() != i2) {
            this.f412f.setVisibility(i2);
        }
        setIcon(pVar.getIcon());
        setEnabled(pVar.isEnabled());
        setSubMenuArrowVisible(pVar.hasSubMenu());
        setContentDescription(pVar.q);
    }

    @Override // androidx.appcompat.view.menu.a0
    public p getItemData() {
        return this.f408a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f416j);
        TextView textView = (TextView) findViewById(androidx.appcompat.f.title);
        this.f410d = textView;
        int i2 = this.f417k;
        if (i2 != -1) {
            textView.setTextAppearance(this.f418l, i2);
        }
        this.f412f = (TextView) findViewById(androidx.appcompat.f.shortcut);
        ImageView imageView = (ImageView) findViewById(androidx.appcompat.f.submenuarrow);
        this.f413g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.f414h = (ImageView) findViewById(androidx.appcompat.f.group_divider);
        this.f415i = (LinearLayout) findViewById(androidx.appcompat.f.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.b != null && this.f419m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f409c == null && this.f411e == null) {
            return;
        }
        if ((this.f408a.x & 4) != 0) {
            if (this.f409c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(androidx.appcompat.g.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f409c = radioButton;
                LinearLayout linearLayout = this.f415i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f409c;
            view = this.f411e;
        } else {
            if (this.f411e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(androidx.appcompat.g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f411e = checkBox;
                LinearLayout linearLayout2 = this.f415i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f411e;
            view = this.f409c;
        }
        if (z) {
            compoundButton.setChecked(this.f408a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f411e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f409c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f408a.x & 4) != 0) {
            if (this.f409c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(androidx.appcompat.g.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f409c = radioButton;
                LinearLayout linearLayout = this.f415i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f409c;
        } else {
            if (this.f411e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(androidx.appcompat.g.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f411e = checkBox;
                LinearLayout linearLayout2 = this.f415i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f411e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.q = z;
        this.f419m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f414h;
        if (imageView != null) {
            imageView.setVisibility((this.o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        n nVar = this.f408a.n;
        boolean z = this.q;
        if (z || this.f419m) {
            ImageView imageView = this.b;
            if (imageView == null && drawable == null && !this.f419m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(androidx.appcompat.g.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.b = imageView2;
                LinearLayout linearLayout = this.f415i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f419m) {
                this.b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.b;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.b.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f410d;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.f410d.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.f410d.getVisibility() != 0) {
                this.f410d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.a.listMenuViewStyle);
    }
}
