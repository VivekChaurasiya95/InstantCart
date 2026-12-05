package in.swiggy.dls.componentkit.reels;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.m;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.y1;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.menuitem.d0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.internal.u;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u000fR\"\u0010#\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0013R\"\u0010%\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010\u0013R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\"\u00107\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00109\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001f\u001a\u0004\b9\u0010!\"\u0004\b:\u0010\u0013R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010L\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010C\u001a\u0004\bJ\u0010E\"\u0004\bK\u0010GR$\u0010P\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010C\u001a\u0004\bN\u0010E\"\u0004\bO\u0010GR\u0017\u0010V\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lin/swiggy/dls/componentkit/reels/ReelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/reels/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/reels/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/reels/e;)V", "", "isMuted", "setMuteIcon", "(Z)V", "Lin/swiggy/dls/componentkit/databinding/y1;", "a", "Lin/swiggy/dls/componentkit/databinding/y1;", "getBinding", "()Lin/swiggy/dls/componentkit/databinding/y1;", CLConstants.CRED_TYPE_BINDING, "b", "Lin/swiggy/dls/componentkit/reels/e;", "getModel", "setModel", "c", "Z", "getHasAppliedBottomInset", "()Z", "setHasAppliedBottomInset", "hasAppliedBottomInset", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "isVisible", "setVisible", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "getAutoScrollHandler", "()Landroid/os/Handler;", "autoScrollHandler", "f", "getResetScrollHandler", "resetScrollHandler", "Lin/swiggy/android/dls/icon/Icon;", "g", "Lin/swiggy/android/dls/icon/Icon;", "getInternalState", "()Lin/swiggy/android/dls/icon/Icon;", "setInternalState", "(Lin/swiggy/android/dls/icon/Icon;)V", "internalState", "h", "isTouchedByUser", "setTouchedByUser", "Landroidx/databinding/ObservableBoolean;", "i", "Landroidx/databinding/ObservableBoolean;", "getLoadingVisibility", "()Landroidx/databinding/ObservableBoolean;", "loadingVisibility", "Landroidx/databinding/m;", "k", "Landroidx/databinding/m;", "getFavouriteStateChangePropertyChangedCallback", "()Landroidx/databinding/m;", "setFavouriteStateChangePropertyChangedCallback", "(Landroidx/databinding/m;)V", "favouriteStateChangePropertyChangedCallback", "l", "getShowThumbnailPropertyChangedCallback", "setShowThumbnailPropertyChangedCallback", "showThumbnailPropertyChangedCallback", "m", "getProgressPropertyChangedCallback", "setProgressPropertyChangedCallback", "progressPropertyChangedCallback", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "getAutoScrollRunnable", "()Ljava/lang/Runnable;", "autoScrollRunnable", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReelView extends ConstraintLayout {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final y1 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public e model;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public boolean hasAppliedBottomInset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public boolean isVisible;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final Handler autoScrollHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Handler resetScrollHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Icon internalState;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isTouchedByUser;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final ObservableBoolean loadingVisibility;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f81665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public m favouriteStateChangePropertyChangedCallback;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public m showThumbnailPropertyChangedCallback;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public m progressPropertyChangedCallback;
    public final com.google.android.material.snackbar.g n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ReelView$binding$1.b);
        aVarO.getClass();
        this.binding = (y1) aVarO;
        this.autoScrollHandler = new Handler(Looper.getMainLooper());
        this.resetScrollHandler = new Handler(Looper.getMainLooper());
        this.internalState = Icon.PLAY_24_DP;
        this.loadingVisibility = new ObservableBoolean(false);
        this.n = new com.google.android.material.snackbar.g(this, 17);
    }

    @NotNull
    public final Handler getAutoScrollHandler() {
        return this.autoScrollHandler;
    }

    @NotNull
    public final Runnable getAutoScrollRunnable() {
        return this.n;
    }

    @NotNull
    public final y1 getBinding() {
        return this.binding;
    }

    public final m getFavouriteStateChangePropertyChangedCallback() {
        return this.favouriteStateChangePropertyChangedCallback;
    }

    public final boolean getHasAppliedBottomInset() {
        return this.hasAppliedBottomInset;
    }

    @NotNull
    public final Icon getInternalState() {
        return this.internalState;
    }

    @NotNull
    public final ObservableBoolean getLoadingVisibility() {
        return this.loadingVisibility;
    }

    public final e getModel() {
        return this.model;
    }

    public final m getProgressPropertyChangedCallback() {
        return this.progressPropertyChangedCallback;
    }

    @NotNull
    public final Handler getResetScrollHandler() {
        return this.resetScrollHandler;
    }

    public final m getShowThumbnailPropertyChangedCallback() {
        return this.showThumbnailPropertyChangedCallback;
    }

    public final void l() {
        ObservableBoolean observableBoolean;
        e eVar = this.model;
        boolean z = (eVar == null || (observableBoolean = eVar.f81682i) == null) ? false : observableBoolean.b;
        Icon icon = z ? Icon.GENERIC_HEART_FILLED_24_DP : Icon.GENERIC_HEART_24_DP;
        y1 y1Var = this.binding;
        DlsIcon dlsIcon = y1Var.f80809f;
        DlsIcon dlsIcon2 = y1Var.f80809f;
        dlsIcon.setIcon(icon);
        dlsIcon2.setIconTint(z ? IconColor.COLOR_NEGATIVE : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
        x0.m(dlsIcon2, androidx.core.view.accessibility.b.f9870f, getResources().getString(z ? l.remove_favourite : l.dls_ck_add_to_favorites), new f(this, 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.autoScrollHandler.removeCallbacksAndMessages(null);
        this.resetScrollHandler.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }

    public void setDataModel(@NotNull final e model) {
        DlsIcon dlsIcon;
        DlsIcon dlsIcon2;
        DlsTextView dlsTextView;
        int i2;
        e eVar;
        ObservableInt observableInt;
        e eVar2;
        ObservableBoolean observableBoolean;
        e eVar3;
        ObservableBoolean observableBoolean2;
        model.getClass();
        m mVar = this.favouriteStateChangePropertyChangedCallback;
        if (mVar != null && (eVar3 = this.model) != null && (observableBoolean2 = eVar3.f81682i) != null) {
            observableBoolean2.y3(mVar);
        }
        m mVar2 = this.showThumbnailPropertyChangedCallback;
        if (mVar2 != null && (eVar2 = this.model) != null && (observableBoolean = eVar2.f81683j) != null) {
            observableBoolean.y3(mVar2);
        }
        m mVar3 = this.progressPropertyChangedCallback;
        if (mVar3 != null && (eVar = this.model) != null && (observableInt = eVar.f81684k) != null) {
            observableInt.y3(mVar3);
        }
        this.model = model;
        in.swiggy.android.dls.imageloading.e eVar4 = model.f81677d;
        String str = eVar4.f45173a;
        ObservableBoolean observableBoolean3 = model.f81683j;
        ArrayList arrayList = model.f81678e;
        boolean z = model.f81685l;
        final int i3 = 0;
        final int i4 = 1;
        y1 y1Var = this.binding;
        if (!z || this.hasAppliedBottomInset) {
            this.hasAppliedBottomInset = true;
        } else {
            u.f(y1Var.b, false, true);
            u.v(y1Var.f80808e, new in.swiggy.dls.componentkit.bindingadapter.b(1, false, true));
            this.hasAppliedBottomInset = true;
        }
        DlsTextView dlsTextView2 = y1Var.f80812i;
        ImageCard imageCard = y1Var.r;
        DlsIcon dlsIcon3 = y1Var.f80809f;
        DlsIcon dlsIcon4 = y1Var.f80811h;
        DlsTextView dlsTextView3 = y1Var.f80808e;
        DlsTextView dlsTextView4 = y1Var.f80807d;
        DlsTextView dlsTextView5 = y1Var.f80815l;
        DlsTextView dlsTextView6 = y1Var.q;
        DlsIcon dlsIcon5 = y1Var.o;
        ImageCard imageCard2 = y1Var.f80810g;
        SeekBar seekBar = y1Var.n;
        ViewPager2 viewPager2 = y1Var.f80813j;
        dlsTextView2.setText(model.f81675a);
        dlsTextView6.setText(model.f81680g);
        dlsTextView5.setText(model.b);
        dlsTextView4.setText(model.f81681h);
        final int i5 = 2;
        Iterator it = a0.j(y1Var.f80812i, y1Var.f80816m, dlsTextView5, dlsTextView6, dlsTextView4, y1Var.f80806c).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.reels.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i3;
                    e eVar5 = model;
                    switch (i6) {
                        case 0:
                            int i7 = ReelView.o;
                            eVar5.f81686m.invoke();
                            break;
                        case 1:
                            int i8 = ReelView.o;
                            eVar5.n.invoke();
                            break;
                        case 2:
                            int i9 = ReelView.o;
                            eVar5.o.invoke();
                            break;
                        case 3:
                            int i10 = ReelView.o;
                            eVar5.p.invoke();
                            break;
                        default:
                            int i11 = ReelView.o;
                            eVar5.u.invoke();
                            break;
                    }
                }
            });
        }
        seekBar.setOnSeekBarChangeListener(new j(model));
        seekBar.setThumbOffset(0);
        seekBar.setPadding(0, 0, 0, 0);
        dlsTextView3.setOnClickListener(new d0(i5, model, this));
        imageCard2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.reels.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i4;
                e eVar5 = model;
                switch (i6) {
                    case 0:
                        int i7 = ReelView.o;
                        eVar5.f81686m.invoke();
                        break;
                    case 1:
                        int i8 = ReelView.o;
                        eVar5.n.invoke();
                        break;
                    case 2:
                        int i9 = ReelView.o;
                        eVar5.o.invoke();
                        break;
                    case 3:
                        int i10 = ReelView.o;
                        eVar5.p.invoke();
                        break;
                    default:
                        int i11 = ReelView.o;
                        eVar5.u.invoke();
                        break;
                }
            }
        });
        dlsIcon5.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.reels.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                e eVar5 = model;
                switch (i6) {
                    case 0:
                        int i7 = ReelView.o;
                        eVar5.f81686m.invoke();
                        break;
                    case 1:
                        int i8 = ReelView.o;
                        eVar5.n.invoke();
                        break;
                    case 2:
                        int i9 = ReelView.o;
                        eVar5.o.invoke();
                        break;
                    case 3:
                        int i10 = ReelView.o;
                        eVar5.p.invoke();
                        break;
                    default:
                        int i11 = ReelView.o;
                        eVar5.u.invoke();
                        break;
                }
            }
        });
        final int i6 = 3;
        dlsIcon4.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.reels.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                e eVar5 = model;
                switch (i7) {
                    case 0:
                        int i8 = ReelView.o;
                        eVar5.f81686m.invoke();
                        break;
                    case 1:
                        int i9 = ReelView.o;
                        eVar5.n.invoke();
                        break;
                    case 2:
                        int i10 = ReelView.o;
                        eVar5.o.invoke();
                        break;
                    case 3:
                        int i11 = ReelView.o;
                        eVar5.p.invoke();
                        break;
                    default:
                        int i12 = ReelView.o;
                        eVar5.u.invoke();
                        break;
                }
            }
        });
        final int i7 = 4;
        dlsIcon3.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.componentkit.reels.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i7;
                e eVar5 = model;
                switch (i8) {
                    case 0:
                        int i9 = ReelView.o;
                        eVar5.f81686m.invoke();
                        break;
                    case 1:
                        int i10 = ReelView.o;
                        eVar5.n.invoke();
                        break;
                    case 2:
                        int i11 = ReelView.o;
                        eVar5.o.invoke();
                        break;
                    case 3:
                        int i12 = ReelView.o;
                        eVar5.p.invoke();
                        break;
                    default:
                        int i13 = ReelView.o;
                        eVar5.u.invoke();
                        break;
                }
            }
        });
        y1Var.s.setOnTouchListener(new in.swiggy.android.dls.bottomhalfcards.c(i7, this, model));
        v0 adapter = viewPager2.getAdapter();
        d dVar = adapter instanceof d ? (d) adapter : null;
        if (dVar == null) {
            dlsIcon = dlsIcon3;
            dlsIcon2 = dlsIcon4;
            dlsTextView = dlsTextView3;
            d dVar2 = new d(new ReelView$updateUI$adapter$1(0, this, ReelView.class, "onTouched", "onTouched()V", 0));
            i2 = 0;
            viewPager2.setOrientation(0);
            viewPager2.setAdapter(dVar2);
            dVar = dVar2;
        } else {
            dlsIcon = dlsIcon3;
            dlsIcon2 = dlsIcon4;
            dlsTextView = dlsTextView3;
            i2 = 0;
        }
        if (!arrayList.isEmpty()) {
            dVar.f81674e.b(arrayList, null);
            viewPager2.setCurrentItem(i2);
            model.q.invoke(Integer.valueOf(i2));
        }
        dlsTextView.setVisibility(!arrayList.isEmpty() ? 0 : 8);
        viewPager2.setUserInputEnabled(arrayList.size() > 1);
        viewPager2.setVisibility(arrayList.isEmpty() ? 8 : 0);
        seekBar.setVisibility(0);
        y1Var.p.setVisibility(arrayList.isEmpty() ? 0 : 8);
        imageCard.setVisibility(observableBoolean3.b ? 0 : 8);
        in.swiggy.android.dls.imageloading.e eVar5 = model.f81676c;
        String str2 = eVar5.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar5.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar5.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str2).height, imageCard.getLayoutParams().width, str2), imageCard.getImageView$lib_release());
        in.swiggy.android.dls.imageloading.h hVar2 = eVar4.b;
        in.swiggy.android.dls.imageloading.g gVar2 = eVar4.f45174c;
        gVar2.a(hVar2.b(j4.d(imageCard2, gVar2, hVar2, str).height, imageCard2.getLayoutParams().width, str), imageCard2.getImageView$lib_release(), new com.google.android.gms.dynamic.d(imageCard2, 22));
        imageCard2.setVisibility(str.length() > 0 ? 0 : 8);
        l();
        ObservableBoolean observableBoolean4 = model.f81682i;
        in.swiggy.android.mvvm.viewmodels.j jVar = new in.swiggy.android.mvvm.viewmodels.j(this, 19);
        this.favouriteStateChangePropertyChangedCallback = jVar;
        observableBoolean4.z(jVar);
        i iVar = new i(this, model, 0);
        this.favouriteStateChangePropertyChangedCallback = iVar;
        observableBoolean3.z(iVar);
        ObservableInt observableInt2 = model.f81684k;
        i iVar2 = new i(this, model, 1);
        this.progressPropertyChangedCallback = iVar2;
        observableInt2.z(iVar2);
        l();
        dlsIcon5.setContentDescription(getResources().getString(l.share_button));
        dlsIcon2.setContentDescription(getResources().getString(l.mute_button));
        dlsIcon.setContentDescription(getResources().getString(l.favourite_button));
        x0.m(dlsIcon5, androidx.core.view.accessibility.b.f9870f, getResources().getString(l.share_button), new f(this, 2));
    }

    public final void setFavouriteStateChangePropertyChangedCallback(m mVar) {
        this.favouriteStateChangePropertyChangedCallback = mVar;
    }

    public final void setHasAppliedBottomInset(boolean z) {
        this.hasAppliedBottomInset = z;
    }

    public final void setInternalState(@NotNull Icon icon) {
        icon.getClass();
        this.internalState = icon;
    }

    public final void setModel(e eVar) {
        this.model = eVar;
    }

    public final void setMuteIcon(boolean isMuted) {
        Icon icon = isMuted ? Icon.UNMUTE_24_DP : Icon.MUTE_24_DP;
        y1 y1Var = this.binding;
        y1Var.f80811h.setIcon(icon);
        x0.m(y1Var.f80811h, androidx.core.view.accessibility.b.f9870f, getResources().getString(isMuted ? l.unmute : l.mute), new f(this, 0));
    }

    public final void setProgressPropertyChangedCallback(m mVar) {
        this.progressPropertyChangedCallback = mVar;
    }

    public final void setShowThumbnailPropertyChangedCallback(m mVar) {
        this.showThumbnailPropertyChangedCallback = mVar;
    }

    public final void setTouchedByUser(boolean z) {
        this.isTouchedByUser = z;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m397getDataModel() {
        return this.model;
    }
}
