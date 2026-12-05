package in.swiggy.dls.do_component_kit.vouchercard.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.h;
import com.facebook.appevents.iap.t;
import com.google.android.material.imageview.ShapeableImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.ExpiryTimerDataModel;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.databinding.q1;
import in.swiggy.dls.do_component_kit.expirytimer.ui.ExpiryTimerView;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.j;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/do_component_kit/vouchercard/ui/VoucherCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/d;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/d;)V", "value", "b", "Lin/swiggy/dls/do_component_kit/vouchercard/datamodel/d;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VoucherCardView extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83338j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f83339a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.d model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableField f83340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f83341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField f83342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField f83343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f83344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f83345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.view.recycler.c f83346i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f83339a = (q1) h.d(LayoutInflater.from(context), g.dls_ck_voucher_card, this, true, null);
        this.f83346i = new in.swiggy.dls.componentkit.view.recycler.c(4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:106:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:108:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:111:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x041d  */
    /* JADX WARN: Code duplicated, block: B:114:0x041f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0425  */
    /* JADX WARN: Code duplicated, block: B:119:0x0429  */
    /* JADX WARN: Code duplicated, block: B:122:0x0431  */
    /* JADX WARN: Code duplicated, block: B:124:0x0442  */
    /* JADX WARN: Code duplicated, block: B:132:0x0480  */
    /* JADX WARN: Code duplicated, block: B:133:0x0483  */
    /* JADX WARN: Code duplicated, block: B:136:0x0490  */
    /* JADX WARN: Code duplicated, block: B:144:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:148:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:156:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:157:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:160:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:166:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:170:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:174:0x0226 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x021c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0223  */
    /* JADX WARN: Code duplicated, block: B:52:0x023f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0244  */
    /* JADX WARN: Code duplicated, block: B:58:0x0258  */
    /* JADX WARN: Code duplicated, block: B:60:0x0265  */
    /* JADX WARN: Code duplicated, block: B:63:0x028b  */
    /* JADX WARN: Code duplicated, block: B:64:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x02da  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x0305  */
    /* JADX WARN: Code duplicated, block: B:84:0x030a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0317  */
    /* JADX WARN: Code duplicated, block: B:89:0x031b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0322  */
    /* JADX WARN: Code duplicated, block: B:95:0x032e  */
    /* JADX WARN: Code duplicated, block: B:96:0x033d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0390  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [int] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13, types: [android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [android.view.View, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [android.text.SpannableString, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v29, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.view.View, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View, androidx.appcompat.widget.AppCompatImageView] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.view.View, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setModel(in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar) {
        int i2;
        AppCompatImageView appCompatImageView;
        Boolean bool;
        Boolean bool2;
        q1 q1Var;
        LinearLayout linearLayout;
        DlsTextView dlsTextView;
        ?? r6;
        char c2;
        boolean z;
        q1 q1Var2;
        String str;
        Object failure;
        Integer num;
        String str2;
        AppCompatImageView appCompatImageView2;
        ViewGroup.LayoutParams layoutParams;
        in.swiggy.android.dls.imageloading.e eVar;
        Boolean bool3;
        in.swiggy.android.dls.imageloading.e eVar2;
        ImageCard imageCard;
        DoTextInfoV2 doTextInfoV2;
        Boolean bool4;
        Boolean bool5;
        String str3;
        Integer numValueOf;
        ?? r11;
        int dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams2;
        ?? r13;
        ?? r14;
        Boolean bool6;
        boolean zE;
        int dimensionPixelSize2;
        ViewGroup.LayoutParams layoutParams3;
        androidx.constraintlayout.widget.e eVar3;
        f fVar;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar2;
        ObservableField observableField;
        f fVar2;
        f fVar3;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar3;
        ObservableField observableField2;
        f fVar4;
        f fVar5;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar4;
        ObservableField observableField3;
        f fVar6;
        in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar5;
        ObservableInt observableInt;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ?? r5;
        ?? r10;
        this.model = dVar;
        if (dVar != null) {
            w wVar = dVar.t;
            DoTextInfoV2 doTextInfoV3 = dVar.f83303e;
            double d2 = dVar.b;
            double d3 = dVar.f83301c;
            in.swiggy.dls.common_component_kit.model.g gVar = dVar.f83308j;
            int i3 = gVar.b;
            in.swiggy.android.dls.imageloading.e eVar4 = dVar.B;
            DoTextInfoV2 doTextInfoV4 = dVar.z;
            Boolean bool7 = dVar.f83300a;
            Boolean bool8 = dVar.f83304f;
            q1 q1Var3 = this.f83339a;
            LinearLayout linearLayout2 = q1Var3.z;
            ?? r8 = q1Var3.J;
            AppCompatImageView appCompatImageView3 = q1Var3.N;
            ?? r9 = q1Var3.O;
            DlsTextView dlsTextView2 = q1Var3.H;
            ShapeableImageView shapeableImageView = q1Var3.L;
            ConstraintLayout constraintLayout = q1Var3.C;
            FrameLayout frameLayout = q1Var3.R;
            ?? r12 = q1Var3.G;
            ImageCard imageCard2 = q1Var3.D;
            ?? r15 = q1Var3.I;
            ?? r16 = q1Var3.M;
            FrameLayout frameLayout2 = q1Var3.y;
            DlsStrikethroughTextView dlsStrikethroughTextView = q1Var3.Q;
            AppCompatImageView appCompatImageView4 = q1Var3.A;
            SemiCircleBackgroundView semiCircleBackgroundView = q1Var3.F;
            ExpiryTimerView expiryTimerView = q1Var3.K;
            linearLayout2.getClass();
            linearLayout2.setVisibility(8);
            expiryTimerView.getClass();
            expiryTimerView.setVisibility(8);
            Boolean bool9 = Boolean.TRUE;
            if (Intrinsics.e(bool8, bool9)) {
                semiCircleBackgroundView.setPercentage(0.69f);
            } else {
                semiCircleBackgroundView.setPercentage(0.77f);
            }
            semiCircleBackgroundView.setCircleRadius(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_6dp));
            semiCircleBackgroundView.setCornerRadius(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp));
            semiCircleBackgroundView.a(CardThemeColor.COLOR_BACKGROUND_PRIMARY, 2.0f);
            setOnClickListener(new q(this, 21));
            if (bool7.equals(bool9)) {
                l(dVar.v);
                appCompatImageView = appCompatImageView3;
                bool2 = bool7;
                bool = bool8;
                q1Var = q1Var3;
                linearLayout = linearLayout2;
                dlsTextView = dlsTextView2;
            } else {
                AddItemButtonV2 addItemButtonV2 = q1Var3.x;
                shapeableImageView.getClass();
                shapeableImageView.clearColorFilter();
                imageCard2.setShouldGrayscale(false);
                if (dVar.u) {
                    addItemButtonV2.getClass();
                    i2 = 8;
                    addItemButtonV2.setVisibility(8);
                } else {
                    i2 = 8;
                    addItemButtonV2.getClass();
                    addItemButtonV2.setVisibility(0);
                }
                UnavailableItemButtonV2 unavailableItemButtonV2 = q1Var3.P;
                unavailableItemButtonV2.getClass();
                unavailableItemButtonV2.setVisibility(i2);
                addItemButtonV2.getClass();
                ViewGroup.LayoutParams layoutParams4 = addItemButtonV2.getLayoutParams();
                if (layoutParams4 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams4.height = getResources().getDimensionPixelSize(wVar.b);
                addItemButtonV2.setLayoutParams(layoutParams4);
                appCompatImageView = appCompatImageView3;
                bool = bool8;
                bool2 = bool7;
                q1Var = q1Var3;
                linearLayout = linearLayout2;
                dlsTextView = dlsTextView2;
                addItemButtonV2.setDataModel(new in.swiggy.android.dls.addbutton.g(wVar, new in.swiggy.android.widget_item_textbanner.c(dVar, 14), new in.swiggy.dls.componentkit.searchbar.hint.c(9, q1Var3, dVar), dVar.n, null, 0, null, null, null, AddItemButtonV2Variant.DEFAULT, null, null, null, null, null, null, null, 261088));
            }
            ExpiryTimerDataModel expiryTimerDataModel = dVar.w;
            if (expiryTimerDataModel == null) {
                r6 = 0;
                r6 = 0;
                r6 = 0;
                r6 = 0;
                r6 = 0;
                c2 = '\b';
                if (doTextInfoV4 != 0) {
                    LinearLayout linearLayout3 = linearLayout;
                    linearLayout3.setVisibility(0);
                    if (eVar4 == 0 || (str2 = eVar4.f45173a) == null) {
                        z = true;
                    } else {
                        z = true;
                        if (!StringsKt.T(str2)) {
                            appCompatImageView4.getClass();
                            if (!StringsKt.T(str2)) {
                                appCompatImageView2 = appCompatImageView4;
                                eVar4.f45174c.a(eVar4.b.b(-1, -1, str2), appCompatImageView2, this.f83346i);
                            } else {
                                appCompatImageView2 = appCompatImageView4;
                            }
                            in.swiggy.android.nux.fragments.b.n0(appCompatImageView2, false);
                        }
                        q1Var2 = q1Var;
                        DlsTextView dlsTextView3 = q1Var2.B;
                        dlsTextView3.getClass();
                        androidx.compose.ui.contentcapture.b.j(dlsTextView3, doTextInfoV4);
                        str = dVar.A;
                        if (str != null) {
                            if (StringsKt.T(str)) {
                                str = null;
                            }
                            if (str != null) {
                                try {
                                    k kVar = Result.b;
                                    failure = Integer.valueOf(Color.parseColor(str));
                                } catch (Throwable th) {
                                    k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (failure instanceof Result.Failure) {
                                    failure = null;
                                }
                                num = (Integer) failure;
                                if (num != null) {
                                    linearLayout3.setBackgroundTintList(ColorStateList.valueOf(num.intValue()));
                                }
                            }
                        }
                    }
                    r31.getClass();
                    in.swiggy.android.nux.fragments.b.P(appCompatImageView4, false);
                    q1Var2 = q1Var;
                    DlsTextView dlsTextView4 = q1Var2.B;
                    dlsTextView4.getClass();
                    androidx.compose.ui.contentcapture.b.j(dlsTextView4, doTextInfoV4);
                    str = dVar.A;
                    if (str != null) {
                        if (StringsKt.T(str)) {
                            str = null;
                        }
                        if (str != null) {
                            k kVar3 = Result.b;
                            failure = Integer.valueOf(Color.parseColor(str));
                            if (failure instanceof Result.Failure) {
                                failure = null;
                            }
                            num = (Integer) failure;
                            if (num != null) {
                                linearLayout3.setBackgroundTintList(ColorStateList.valueOf(num.intValue()));
                            }
                        }
                    }
                }
                r21.getClass();
                layoutParams = r21.getLayoutParams();
                if (layoutParams != null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams.height = i3;
                shapeableImageView.setLayoutParams(layoutParams);
                eVar = dVar.f83307i;
                if (eVar != null) {
                    eVar.f45174c.a(eVar.b.b(i3, gVar.f79647a, eVar.f45173a), shapeableImageView, new in.swiggy.dls.componentkit.restaurantlist.usecase.a(5));
                }
                bool3 = Boolean.TRUE;
                Boolean bool10 = bool2;
                t.P(shapeableImageView, bool10.equals(bool3));
                eVar2 = dVar.f83309k;
                if (eVar2 != null) {
                    ?? r17 = q1Var2.E;
                    r17.getClass();
                    r17.setVisibility(r6);
                    imageCard2.getClass();
                    String str4 = eVar2.f45173a;
                    in.swiggy.android.dls.imageloading.h hVar = eVar2.b;
                    in.swiggy.android.dls.imageloading.g gVar2 = eVar2.f45174c;
                    imageCard = imageCard2;
                    o6.w(imageCard, gVar2, hVar.b(j4.d(imageCard, gVar2, hVar, str4).height, imageCard.getLayoutParams().width, str4), imageCard.getImageView$lib_release());
                } else {
                    imageCard = imageCard2;
                }
                imageCard.setShouldGrayscale(bool10.equals(bool3));
                doTextInfoV2 = dVar.f83305g;
                bool4 = dVar.x;
                bool5 = dVar.y;
                str3 = doTextInfoV2.f79601a;
                if (bool4.equals(bool3)) {
                    numValueOf = Integer.valueOf(i.dls_ic_veg_12dp);
                } else if (bool5.equals(bool3)) {
                    numValueOf = Integer.valueOf(i.dls_ic_non_veg_12dp);
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null || str3 == null || StringsKt.T(str3)) {
                    r11 = r6;
                } else {
                    r11 = z;
                }
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
                r23.getClass();
                layoutParams2 = r23.getLayoutParams();
                if (layoutParams2 != null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                androidx.constraintlayout.widget.e eVar5 = (androidx.constraintlayout.widget.e) layoutParams2;
                r13 = dimensionPixelSize;
                if (r11 == 0) {
                    r13 = r6;
                }
                ((ViewGroup.MarginLayoutParams) eVar5).topMargin = r13;
                frameLayout.setLayoutParams(eVar5);
                r24.getClass();
                if (r11 != 0) {
                    r14 = r6;
                } else {
                    r14 = c2;
                }
                r12.setVisibility(r14);
                if (r11 != 0) {
                    r12.setImageResource(numValueOf.intValue());
                }
                if (r11 == 0) {
                    dlsTextView.getClass();
                    ?? r18 = dlsTextView;
                    androidx.compose.ui.contentcapture.b.j(r18, doTextInfoV2);
                    r18.setIncludeFontPadding(r6);
                    r18.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                } else {
                    ?? r19 = dlsTextView;
                    int dimensionPixelSize3 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_2dp) + getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
                    r19.getClass();
                    androidx.compose.ui.contentcapture.b.j(r19, doTextInfoV2);
                    ?? spannableString = new SpannableString(str3);
                    spannableString.setSpan(new LeadingMarginSpan.Standard(dimensionPixelSize3, r6), r6, spannableString.length(), 33);
                    r19.setText(spannableString);
                    r19.setIncludeFontPadding(r6);
                    r19.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                q1Var2.w.setText(m.Q(s.s(r16)));
                dlsStrikethroughTextView.setText(s.q(d2));
                if (d2 == d3) {
                    ViewGroup.LayoutParams layoutParams5 = r28.getLayoutParams();
                    layoutParams5.getClass();
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.gravity = 16;
                    frameLayout2.setLayoutParams(layoutParams6);
                    in.swiggy.android.nux.fragments.b.P(dlsStrikethroughTextView, r6);
                } else {
                    ViewGroup.LayoutParams layoutParams7 = r28.getLayoutParams();
                    layoutParams7.getClass();
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.gravity = 80;
                    r28.setLayoutParams(layoutParams8);
                    in.swiggy.android.nux.fragments.b.n0(dlsStrikethroughTextView, r6);
                }
                bool6 = bool;
                zE = Intrinsics.e(bool6, bool3);
                dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
                r22.getClass();
                layoutParams3 = r22.getLayoutParams();
                if (layoutParams3 != null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    return;
                }
                eVar3 = (androidx.constraintlayout.widget.e) layoutParams3;
                if (zE) {
                    eVar3.f9454j = -1;
                    ((ViewGroup.MarginLayoutParams) eVar3).topMargin = r6;
                } else {
                    eVar3.f9454j = frameLayout.getId();
                    ((ViewGroup.MarginLayoutParams) eVar3).topMargin = dimensionPixelSize2;
                    eVar3.F = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                constraintLayout.setLayoutParams(eVar3);
                if (Intrinsics.e(bool6, bool3)) {
                    r19.getClass();
                    r9.setVisibility(r6);
                    androidx.compose.ui.contentcapture.b.j(r9, dVar.f83302d);
                    appCompatImageView.getClass();
                    appCompatImageView.setVisibility(r6);
                    r27.getClass();
                    r16.setVisibility(r6);
                    r16.setText(dVar.C);
                    if (doTextInfoV3.f79603d) {
                        r5 = 1;
                    } else {
                        r5 = r6;
                    }
                    r26.getClass();
                    if (r5 != 0) {
                        r10 = r6;
                    } else {
                        r10 = 8;
                    }
                    r15.setVisibility(r10);
                    if (r5 != 0) {
                        androidx.compose.ui.contentcapture.b.j(r15, doTextInfoV3);
                    }
                    r18.getClass();
                    r8.setVisibility(r6);
                    t.N(constraintLayout, 8);
                } else {
                    AppCompatImageView appCompatImageView5 = appCompatImageView;
                    r19.getClass();
                    r19.setVisibility(8);
                    appCompatImageView5.getClass();
                    appCompatImageView5.setVisibility(8);
                    r27.getClass();
                    r27.setVisibility(8);
                    r26.getClass();
                    r26.setVisibility(8);
                    r18.getClass();
                    r18.setVisibility(8);
                    t.N(constraintLayout, 12);
                }
                fVar = this.f83345h;
                if (fVar != null && (observableField6 = this.f83343f) != null) {
                    observableField6.y3(fVar);
                }
                dVar2 = this.model;
                if (dVar2 != null) {
                    observableField = dVar2.s;
                } else {
                    observableField = null;
                }
                this.f83343f = observableField;
                fVar2 = new f(this, 3);
                this.f83345h = fVar2;
                if (observableField != null) {
                    observableField.z(fVar2);
                }
                fVar3 = this.f83341d;
                if (fVar3 != null && (observableField5 = this.f83340c) != null) {
                    observableField5.y3(fVar3);
                }
                dVar3 = this.model;
                if (dVar3 != null) {
                    observableField2 = dVar3.q;
                } else {
                    observableField2 = null;
                }
                this.f83340c = observableField2;
                fVar4 = new f(this, r6);
                this.f83341d = fVar4;
                if (observableField2 != null) {
                    observableField2.z(fVar4);
                }
                fVar5 = this.f83344g;
                if (fVar5 != null && (observableField4 = this.f83342e) != null) {
                    observableField4.y3(fVar5);
                }
                dVar4 = this.model;
                if (dVar4 != null) {
                    observableField3 = dVar4.r;
                } else {
                    observableField3 = null;
                }
                this.f83342e = observableField3;
                fVar6 = new f(this, 1);
                this.f83344g = fVar6;
                if (observableField3 != null) {
                    observableField3.z(fVar6);
                }
                dVar5 = this.model;
                if (dVar5 != null || (observableInt = dVar5.p) == null) {
                }
                observableInt.z(new f(this, 2));
                return;
            }
            c2 = '\b';
            expiryTimerDataModel.f79609g = new in.swiggy.dls.componentkit.searchbar.hint.c(8, dVar, this);
            r6 = 0;
            expiryTimerView.setVisibility(0);
            expiryTimerView.setExpiryTimerDataModel(expiryTimerDataModel);
            q1Var2 = q1Var;
            z = true;
            r21.getClass();
            layoutParams = r21.getLayoutParams();
            if (layoutParams != null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.height = i3;
            shapeableImageView.setLayoutParams(layoutParams);
            eVar = dVar.f83307i;
            if (eVar != null) {
                eVar.f45174c.a(eVar.b.b(i3, gVar.f79647a, eVar.f45173a), shapeableImageView, new in.swiggy.dls.componentkit.restaurantlist.usecase.a(5));
            }
            bool3 = Boolean.TRUE;
            Boolean bool11 = bool2;
            t.P(shapeableImageView, bool11.equals(bool3));
            eVar2 = dVar.f83309k;
            if (eVar2 != null) {
                ?? r110 = q1Var2.E;
                r110.getClass();
                r110.setVisibility(r6);
                imageCard2.getClass();
                String str5 = eVar2.f45173a;
                in.swiggy.android.dls.imageloading.h hVar2 = eVar2.b;
                in.swiggy.android.dls.imageloading.g gVar3 = eVar2.f45174c;
                imageCard = imageCard2;
                o6.w(imageCard, gVar3, hVar2.b(j4.d(imageCard, gVar3, hVar2, str5).height, imageCard.getLayoutParams().width, str5), imageCard.getImageView$lib_release());
            } else {
                imageCard = imageCard2;
            }
            imageCard.setShouldGrayscale(bool11.equals(bool3));
            doTextInfoV2 = dVar.f83305g;
            bool4 = dVar.x;
            bool5 = dVar.y;
            str3 = doTextInfoV2.f79601a;
            if (bool4.equals(bool3)) {
                numValueOf = Integer.valueOf(i.dls_ic_veg_12dp);
            } else if (bool5.equals(bool3)) {
                numValueOf = Integer.valueOf(i.dls_ic_non_veg_12dp);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                r11 = r6;
            } else {
                r11 = r6;
            }
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
            r23.getClass();
            layoutParams2 = r23.getLayoutParams();
            if (layoutParams2 != null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar6 = (androidx.constraintlayout.widget.e) layoutParams2;
            r13 = dimensionPixelSize;
            if (r11 == 0) {
                r13 = r6;
            }
            ((ViewGroup.MarginLayoutParams) eVar6).topMargin = r13;
            frameLayout.setLayoutParams(eVar6);
            r24.getClass();
            if (r11 != 0) {
                r14 = r6;
            } else {
                r14 = c2;
            }
            r12.setVisibility(r14);
            if (r11 != 0) {
                r12.setImageResource(numValueOf.intValue());
            }
            if (r11 == 0) {
                dlsTextView.getClass();
                ?? r111 = dlsTextView;
                androidx.compose.ui.contentcapture.b.j(r111, doTextInfoV2);
                r111.setIncludeFontPadding(r6);
                r111.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            } else {
                ?? r112 = dlsTextView;
                int dimensionPixelSize4 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_2dp) + getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
                r112.getClass();
                androidx.compose.ui.contentcapture.b.j(r112, doTextInfoV2);
                ?? spannableString2 = new SpannableString(str3);
                spannableString2.setSpan(new LeadingMarginSpan.Standard(dimensionPixelSize4, r6), r6, spannableString2.length(), 33);
                r112.setText(spannableString2);
                r112.setIncludeFontPadding(r6);
                r112.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            }
            q1Var2.w.setText(m.Q(s.s(r16)));
            dlsStrikethroughTextView.setText(s.q(d2));
            if (d2 == d3) {
                ViewGroup.LayoutParams layoutParams9 = r28.getLayoutParams();
                layoutParams9.getClass();
                LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) layoutParams9;
                layoutParams10.gravity = 16;
                frameLayout2.setLayoutParams(layoutParams10);
                in.swiggy.android.nux.fragments.b.P(dlsStrikethroughTextView, r6);
            } else {
                ViewGroup.LayoutParams layoutParams11 = r28.getLayoutParams();
                layoutParams11.getClass();
                LinearLayout.LayoutParams layoutParams12 = (LinearLayout.LayoutParams) layoutParams11;
                layoutParams12.gravity = 80;
                r28.setLayoutParams(layoutParams12);
                in.swiggy.android.nux.fragments.b.n0(dlsStrikethroughTextView, r6);
            }
            bool6 = bool;
            zE = Intrinsics.e(bool6, bool3);
            dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
            r22.getClass();
            layoutParams3 = r22.getLayoutParams();
            if (layoutParams3 != null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            eVar3 = (androidx.constraintlayout.widget.e) layoutParams3;
            if (zE) {
                eVar3.f9454j = -1;
                ((ViewGroup.MarginLayoutParams) eVar3).topMargin = r6;
            } else {
                eVar3.f9454j = frameLayout.getId();
                ((ViewGroup.MarginLayoutParams) eVar3).topMargin = dimensionPixelSize2;
                eVar3.F = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            constraintLayout.setLayoutParams(eVar3);
            if (Intrinsics.e(bool6, bool3)) {
                r19.getClass();
                r9.setVisibility(r6);
                androidx.compose.ui.contentcapture.b.j(r9, dVar.f83302d);
                appCompatImageView.getClass();
                appCompatImageView.setVisibility(r6);
                r27.getClass();
                r16.setVisibility(r6);
                r16.setText(dVar.C);
                if (doTextInfoV3.f79603d) {
                    r5 = 1;
                } else {
                    r5 = r6;
                }
                r26.getClass();
                if (r5 != 0) {
                    r10 = r6;
                } else {
                    r10 = 8;
                }
                r15.setVisibility(r10);
                if (r5 != 0) {
                    androidx.compose.ui.contentcapture.b.j(r15, doTextInfoV3);
                }
                r18.getClass();
                r8.setVisibility(r6);
                t.N(constraintLayout, 8);
            } else {
                AppCompatImageView appCompatImageView6 = appCompatImageView;
                r19.getClass();
                r19.setVisibility(8);
                appCompatImageView6.getClass();
                appCompatImageView6.setVisibility(8);
                r27.getClass();
                r27.setVisibility(8);
                r26.getClass();
                r26.setVisibility(8);
                r18.getClass();
                r18.setVisibility(8);
                t.N(constraintLayout, 12);
            }
            fVar = this.f83345h;
            if (fVar != null) {
                observableField6.y3(fVar);
            }
            dVar2 = this.model;
            if (dVar2 != null) {
                observableField = dVar2.s;
            } else {
                observableField = null;
            }
            this.f83343f = observableField;
            fVar2 = new f(this, 3);
            this.f83345h = fVar2;
            if (observableField != null) {
                observableField.z(fVar2);
            }
            fVar3 = this.f83341d;
            if (fVar3 != null) {
                observableField5.y3(fVar3);
            }
            dVar3 = this.model;
            if (dVar3 != null) {
                observableField2 = dVar3.q;
            } else {
                observableField2 = null;
            }
            this.f83340c = observableField2;
            fVar4 = new f(this, r6);
            this.f83341d = fVar4;
            if (observableField2 != null) {
                observableField2.z(fVar4);
            }
            fVar5 = this.f83344g;
            if (fVar5 != null) {
                observableField4.y3(fVar5);
            }
            dVar4 = this.model;
            if (dVar4 != null) {
                observableField3 = dVar4.r;
            } else {
                observableField3 = null;
            }
            this.f83342e = observableField3;
            fVar6 = new f(this, 1);
            this.f83344g = fVar6;
            if (observableField3 != null) {
                observableField3.z(fVar6);
            }
            dVar5 = this.model;
            if (dVar5 != null) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public final void l(String str) {
        q1 q1Var = this.f83339a;
        ExpiryTimerView expiryTimerView = q1Var.K;
        expiryTimerView.getClass();
        expiryTimerView.setVisibility(8);
        AddItemButtonV2 addItemButtonV2 = q1Var.x;
        addItemButtonV2.getClass();
        addItemButtonV2.setVisibility(8);
        UnavailableItemButtonV2 unavailableItemButtonV2 = q1Var.P;
        unavailableItemButtonV2.getClass();
        unavailableItemButtonV2.setVisibility(0);
        if (str == null) {
            str = getContext().getString(j.dls_ck_sold_out);
            str.getClass();
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = getContext().getString(j.dls_ck_sold_out);
                str.getClass();
            }
        }
        unavailableItemButtonV2.setLabel(str);
        unavailableItemButtonV2.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        unavailableItemButtonV2.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
        ShapeableImageView shapeableImageView = q1Var.L;
        shapeableImageView.getClass();
        t.P(shapeableImageView, true);
        q1Var.D.setShouldGrayscale(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        super.onDetachedFromWindow();
        f fVar = this.f83345h;
        if (fVar != null && (observableField3 = this.f83343f) != null) {
            observableField3.y3(fVar);
        }
        f fVar2 = this.f83344g;
        if (fVar2 != null && (observableField2 = this.f83342e) != null) {
            observableField2.y3(fVar2);
        }
        f fVar3 = this.f83341d;
        if (fVar3 != null && (observableField = this.f83340c) != null) {
            observableField.y3(fVar3);
        }
        this.f83342e = null;
        this.f83340c = null;
        this.f83343f = null;
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.vouchercard.datamodel.d model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.vouchercard.datamodel.d m470getDataModel() {
        return this.model;
    }
}
