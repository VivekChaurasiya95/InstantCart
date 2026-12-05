package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.QATagType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/QuantityAttributeComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/s0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "inStock", "", "setAvailable", "(Z)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/s0;", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/s0;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class QuantityAttributeComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f73853c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_instamart_item.databinding.v f73854a;
    public in.swiggy.dls.im.componentkit.items.s0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuantityAttributeComponent(Context context, AttributeSet attributeSet, int i2) {
        View viewU;
        super(context, attributeSet, i2);
        context.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.android.widget_instamart_item.f.im_ck_qa_tag, this);
        int i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_container;
        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(this, i3);
        if (linearLayout != null) {
            i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_dot;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i3);
            if (appCompatImageView != null) {
                i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_down_arrow;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i3);
                if (appCompatImageView2 != null) {
                    i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_first;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                    if (dlsTextView != null) {
                        i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_icons;
                        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(this, i3);
                        if (frameLayout != null) {
                            i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_second;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                            if (dlsTextView2 != null) {
                                i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_container;
                                LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(this, i3);
                                if (linearLayout2 != null) {
                                    i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_down_arrow;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(this, i3);
                                    if (appCompatImageView3 != null) {
                                        i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_first;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                        if (dlsTextView3 != null) {
                                            i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_first_container;
                                            LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(this, i3);
                                            if (linearLayout3 != null) {
                                                i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_second;
                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i3);
                                                if (dlsTextView4 != null) {
                                                    i3 = in.swiggy.android.widget_instamart_item.e.qa_tag_split_second_container;
                                                    LinearLayout linearLayout4 = (LinearLayout) com.facebook.appevents.c.u(this, i3);
                                                    if (linearLayout4 != null && (viewU = com.facebook.appevents.c.u(this, (i3 = in.swiggy.android.widget_instamart_item.e.stroke))) != null) {
                                                        this.f73854a = new in.swiggy.android.widget_instamart_item.databinding.v(this, linearLayout, appCompatImageView, appCompatImageView2, dlsTextView, frameLayout, dlsTextView2, linearLayout2, appCompatImageView3, dlsTextView3, linearLayout3, dlsTextView4, linearLayout4, viewU);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
        throw null;
    }

    private final void setAvailable(boolean inStock) {
        in.swiggy.android.widget_instamart_item.databinding.v vVar = this.f73854a;
        if (inStock) {
            vVar.f79229e.setAlpha(1.0f);
            vVar.f79230f.setAlpha(1.0f);
        } else {
            vVar.f79229e.setAlpha(0.5f);
            vVar.f79230f.setAlpha(0.5f);
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.s0 model) {
        String str;
        List list;
        in.swiggy.dls.im.componentkit.items.t0 t0Var;
        String str2;
        List list2;
        in.swiggy.dls.im.componentkit.items.t0 t0Var2;
        List list3;
        in.swiggy.dls.im.componentkit.items.t0 t0Var3;
        String str3;
        List list4;
        in.swiggy.dls.im.componentkit.items.t0 t0Var4;
        String str4;
        List list5;
        in.swiggy.dls.im.componentkit.items.t0 t0Var5;
        in.swiggy.dls.im.componentkit.items.s0 s0Var;
        List list6;
        in.swiggy.dls.im.componentkit.items.t0 t0Var6;
        model.getClass();
        this.b = model;
        List list7 = model.f83989a;
        int size = list7.size();
        String str5 = "";
        in.swiggy.android.widget_instamart_item.databinding.v vVar = this.f73854a;
        final int i2 = 0;
        final int i3 = 1;
        if (size == 1) {
            vVar.f79226a.setVisibility(0);
            in.swiggy.dls.im.componentkit.items.t0 t0Var7 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(0, list7);
            if (t0Var7 != null) {
                LinearLayout linearLayout = vVar.b;
                FrameLayout frameLayout = vVar.f79230f;
                linearLayout.setVisibility(0);
                vVar.f79232h.setVisibility(8);
                DlsTextView dlsTextView = vVar.f79229e;
                dlsTextView.setVisibility(0);
                vVar.f79231g.setVisibility(8);
                QATagType qATagType = t0Var7.b;
                String str6 = t0Var7.f84050a;
                int i4 = o0.f73987a[qATagType.ordinal()];
                if (i4 == 1) {
                    frameLayout.setVisibility(8);
                    linearLayout.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_grey);
                    dlsTextView.setText(str6 != null ? str6 : "");
                    dlsTextView.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                    dlsTextView.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                } else if (i4 == 2) {
                    frameLayout.setVisibility(8);
                    in.swiggy.dls.im.componentkit.items.s0 s0Var2 = this.b;
                    if (s0Var2 == null || !s0Var2.f83991d) {
                        linearLayout.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_grey);
                    } else {
                        linearLayout.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_ai);
                    }
                    dlsTextView.setText(str6 != null ? str6 : "");
                    dlsTextView.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                    dlsTextView.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                } else {
                    if (i4 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    frameLayout.setVisibility(0);
                    vVar.f79228d.setVisibility(0);
                    vVar.f79227c.setVisibility(8);
                    linearLayout.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_orange);
                    dlsTextView.setText(str6 != null ? str6 : "");
                    dlsTextView.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_BOLD);
                    dlsTextView.setTextColor(TextColor.TEXT_COLOR_BUTTON_SECONDARY);
                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.widget.instamart.item.component.n0
                        public final /* synthetic */ QuantityAttributeComponent b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i5 = i3;
                            QuantityAttributeComponent quantityAttributeComponent = this.b;
                            switch (i5) {
                                case 0:
                                    in.swiggy.dls.im.componentkit.items.s0 s0Var3 = quantityAttributeComponent.b;
                                    if (s0Var3 != null) {
                                        s0Var3.b.invoke();
                                    }
                                    break;
                                default:
                                    in.swiggy.dls.im.componentkit.items.s0 s0Var4 = quantityAttributeComponent.b;
                                    if (s0Var4 != null) {
                                        s0Var4.b.invoke();
                                    }
                                    break;
                            }
                        }
                    });
                    if (linearLayout.getWidth() <= 0) {
                        linearLayout.post(new androidx.camera.camera2.internal.compat.c(linearLayout, dlsTextView, this, frameLayout, 18));
                    } else if (getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_18dp) + dlsTextView.getWidth() >= linearLayout.getWidth()) {
                        frameLayout.setVisibility(8);
                    }
                }
            }
        } else if (list7.size() > 1) {
            QuantityAttributeComponent quantityAttributeComponent = vVar.f79226a;
            LinearLayout linearLayout2 = vVar.f79232h;
            quantityAttributeComponent.setVisibility(0);
            in.swiggy.dls.im.componentkit.items.t0 t0Var8 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.firstOrNull(list7);
            QATagType qATagType2 = null;
            QATagType qATagType3 = t0Var8 != null ? t0Var8.b : null;
            in.swiggy.dls.im.componentkit.items.t0 t0Var9 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(1, list7);
            QATagType qATagType4 = t0Var9 != null ? t0Var9.b : null;
            LinearLayout linearLayout3 = vVar.b;
            if (qATagType3 == qATagType4) {
                linearLayout3.setVisibility(0);
                linearLayout2.setVisibility(8);
                DlsTextView dlsTextView2 = vVar.f79229e;
                dlsTextView2.setVisibility(0);
                DlsTextView dlsTextView3 = vVar.f79231g;
                dlsTextView3.setVisibility(0);
                vVar.f79230f.setVisibility(0);
                vVar.f79228d.setVisibility(8);
                vVar.f79227c.setVisibility(0);
                in.swiggy.dls.im.componentkit.items.s0 s0Var3 = this.b;
                if (s0Var3 != null && (list6 = s0Var3.f83989a) != null && (t0Var6 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.firstOrNull(list6)) != null) {
                    qATagType2 = t0Var6.b;
                }
                if (qATagType2 == QATagType.ATTRIBUTES && (s0Var = this.b) != null && s0Var.f83991d) {
                    linearLayout3.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_ai);
                } else {
                    linearLayout3.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_grey);
                }
                in.swiggy.dls.im.componentkit.items.s0 s0Var4 = this.b;
                if (s0Var4 == null || (list5 = s0Var4.f83989a) == null || (t0Var5 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(0, list5)) == null || (str3 = t0Var5.f84050a) == null) {
                    str3 = "";
                }
                dlsTextView2.setText(str3);
                TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                dlsTextView2.setTextStyleV2(textStyleV2);
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                dlsTextView2.setTextColor(textColor);
                in.swiggy.dls.im.componentkit.items.s0 s0Var5 = this.b;
                if (s0Var5 != null && (list4 = s0Var5.f83989a) != null && (t0Var4 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(1, list4)) != null && (str4 = t0Var4.f84050a) != null) {
                    str5 = str4;
                }
                dlsTextView3.setText(str5);
                dlsTextView3.setTextStyleV2(textStyleV2);
                dlsTextView3.setTextColor(textColor);
            } else {
                LinearLayout linearLayout4 = vVar.f79237m;
                DlsTextView dlsTextView4 = vVar.f79236l;
                AppCompatImageView appCompatImageView = vVar.f79233i;
                LinearLayout linearLayout5 = vVar.f79235k;
                linearLayout3.setVisibility(8);
                linearLayout2.setVisibility(0);
                DlsTextView dlsTextView5 = vVar.f79234j;
                in.swiggy.dls.im.componentkit.items.s0 s0Var6 = this.b;
                if (s0Var6 == null || (list3 = s0Var6.f83989a) == null || (t0Var3 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(0, list3)) == null || (str = t0Var3.f84050a) == null) {
                    str = "";
                }
                dlsTextView5.setText(str);
                in.swiggy.dls.im.componentkit.items.s0 s0Var7 = this.b;
                if (s0Var7 != null && (list2 = s0Var7.f83989a) != null && (t0Var2 = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.firstOrNull(list2)) != null) {
                    qATagType2 = t0Var2.b;
                }
                if (qATagType2 == QATagType.SINGLE_QUANTITY) {
                    dlsTextView5.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                    dlsTextView5.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                    appCompatImageView.setVisibility(8);
                    linearLayout5.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_grey);
                } else {
                    dlsTextView5.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_BOLD);
                    dlsTextView5.setTextColor(TextColor.TEXT_COLOR_BUTTON_SECONDARY);
                    appCompatImageView.setVisibility(0);
                    linearLayout5.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_orange_half);
                    linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.widget.instamart.item.component.n0
                        public final /* synthetic */ QuantityAttributeComponent b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i5 = i2;
                            QuantityAttributeComponent quantityAttributeComponent2 = this.b;
                            switch (i5) {
                                case 0:
                                    in.swiggy.dls.im.componentkit.items.s0 s0Var8 = quantityAttributeComponent2.b;
                                    if (s0Var8 != null) {
                                        s0Var8.b.invoke();
                                    }
                                    break;
                                default:
                                    in.swiggy.dls.im.componentkit.items.s0 s0Var9 = quantityAttributeComponent2.b;
                                    if (s0Var9 != null) {
                                        s0Var9.b.invoke();
                                    }
                                    break;
                            }
                        }
                    });
                    if (linearLayout5.getWidth() <= 0) {
                        linearLayout5.post(new androidx.camera.camera2.internal.compat.c(linearLayout5, dlsTextView5, this, appCompatImageView, 18));
                    } else if (getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_18dp) + dlsTextView5.getWidth() >= linearLayout5.getWidth()) {
                        appCompatImageView.setVisibility(8);
                    }
                }
                in.swiggy.dls.im.componentkit.items.s0 s0Var8 = this.b;
                if (s0Var8 != null && (list = s0Var8.f83989a) != null && (t0Var = (in.swiggy.dls.im.componentkit.items.t0) CollectionsKt.W(1, list)) != null && (str2 = t0Var.f84050a) != null) {
                    str5 = str2;
                }
                dlsTextView4.setText(str5);
                dlsTextView4.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                dlsTextView4.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS);
                in.swiggy.dls.im.componentkit.items.s0 s0Var9 = this.b;
                if (s0Var9 == null || !s0Var9.f83991d) {
                    linearLayout4.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_grey);
                } else {
                    linearLayout4.setBackgroundResource(in.swiggy.android.widget_instamart_item.d.im_ck_bg_qa_tag_ai);
                }
            }
        } else {
            vVar.f79226a.setVisibility(8);
        }
        setAvailable(model.f83990c);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.s0 m333getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuantityAttributeComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuantityAttributeComponent(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ QuantityAttributeComponent(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
