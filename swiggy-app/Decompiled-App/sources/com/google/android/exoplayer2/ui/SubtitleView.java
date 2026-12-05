package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.m1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SubtitleView extends FrameLayout implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f19364a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f19366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w0 f19370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f19371i;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19364a = Collections.EMPTY_LIST;
        this.b = d.f19395g;
        this.f19365c = 0.0533f;
        this.f19366d = 0.08f;
        this.f19367e = true;
        this.f19368f = true;
        c cVar = new c(context, 0);
        this.f19370h = cVar;
        this.f19371i = cVar;
        addView(cVar);
        this.f19369g = 1;
    }

    private List<com.google.android.exoplayer2.text.b> getCuesWithStylingPreferencesApplied() {
        if (this.f19367e && this.f19368f) {
            return this.f19364a;
        }
        ArrayList arrayList = new ArrayList(this.f19364a.size());
        for (int i2 = 0; i2 < this.f19364a.size(); i2++) {
            com.google.android.exoplayer2.text.a aVarA = ((com.google.android.exoplayer2.text.b) this.f19364a.get(i2)).a();
            if (!this.f19367e) {
                aVarA.n = false;
                CharSequence charSequence = aVarA.f18980a;
                if (charSequence instanceof Spanned) {
                    if (!(charSequence instanceof Spannable)) {
                        aVarA.f18980a = SpannableString.valueOf(charSequence);
                    }
                    CharSequence charSequence2 = aVarA.f18980a;
                    charSequence2.getClass();
                    Spannable spannable = (Spannable) charSequence2;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof com.google.android.exoplayer2.text.span.b)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                in.swiggy.android.dodineoutwidgets.di.a.E(aVarA);
            } else if (!this.f19368f) {
                in.swiggy.android.dodineoutwidgets.di.a.E(aVarA);
            }
            arrayList.add(aVarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (com.google.android.exoplayer2.util.x.f19759a < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private d getUserCaptionStyle() {
        CaptioningManager captioningManager;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        d dVar = d.f19395g;
        if (i2 < 19 || isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return dVar;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        if (i2 >= 21) {
            return new d(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
        }
        return new d(userStyle.foregroundColor, userStyle.backgroundColor, 0, userStyle.edgeType, userStyle.edgeColor, userStyle.getTypeface());
    }

    private <T extends View & w0> void setView(T t) {
        removeView(this.f19371i);
        View view = this.f19371i;
        if (view instanceof c1) {
            ((c1) view).b.destroy();
        }
        this.f19371i = t;
        this.f19370h = t;
        addView(t);
    }

    public final void a() {
        setStyle(getUserCaptionStyle());
    }

    public final void b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void c() {
        this.f19370h.a(getCuesWithStylingPreferencesApplied(), this.b, this.f19365c, this.f19366d);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onCues(List list) {
        setCues(list);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f19368f = z;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.f19367e = z;
        c();
    }

    public void setBottomPaddingFraction(float f2) {
        this.f19366d = f2;
        c();
    }

    public void setCues(List<com.google.android.exoplayer2.text.b> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f19364a = list;
        c();
    }

    public void setFractionalTextSize(float f2) {
        this.f19365c = f2;
        c();
    }

    public void setStyle(d dVar) {
        this.b = dVar;
        c();
    }

    public void setViewType(int i2) {
        if (this.f19369g == i2) {
            return;
        }
        if (i2 == 1) {
            setView(new c(getContext(), 0));
        } else {
            if (i2 != 2) {
                kotlinx.io.a.w();
                return;
            }
            setView(new c1(getContext()));
        }
        this.f19369g = i2;
    }

    public SubtitleView(Context context) {
        this(context, null);
    }
}
