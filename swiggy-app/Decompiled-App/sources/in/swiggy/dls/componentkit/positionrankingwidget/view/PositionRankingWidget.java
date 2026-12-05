package in.swiggy.dls.componentkit.positionrankingwidget.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002:\u0001\u0012B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0011\"\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 R$\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001d\"\u0004\b$\u0010 ¨\u0006%"}, d2 = {"Lin/swiggy/dls/componentkit/positionrankingwidget/view/PositionRankingWidget;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "Lin/swiggy/dls/componentkit/positionrankingwidget/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "number", "", "setNumber", "(Ljava/lang/String;)V", "", "Lin/swiggy/dls/componentkit/positionrankingwidget/view/a;", "chars", "setOverlappingChars", "([Lin/swiggy/dls/componentkit/positionrankingwidget/view/a;)V", "", "colorList", "setOuterStrokeGradient", "([I)V", "setInnerStrokeGradient", "setFillGradient", "getDataModel", "()Lin/swiggy/dls/componentkit/positionrankingwidget/datamodel/a;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/positionrankingwidget/datamodel/a;)V", "p", "Lin/swiggy/dls/componentkit/positionrankingwidget/datamodel/a;", "getModel", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PositionRankingWidget extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f81514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f81515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f81516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f81517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f81518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f81519m;
    public final ArrayList n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a model;
    public final Rect q;
    public String r;
    public Typeface s;
    public float t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PositionRankingWidget(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        Paint paint = new Paint();
        this.f81514h = paint;
        Paint paint2 = new Paint();
        this.f81515i = paint2;
        Paint paint3 = new Paint();
        this.f81516j = paint3;
        this.f81517k = new int[0];
        this.f81518l = new int[0];
        this.f81519m = new int[0];
        this.n = new ArrayList();
        this.q = new Rect();
        this.r = "";
        this.t = -1.0f;
        for (Paint paint4 : a0.j(paint, paint2, paint3)) {
            paint4.setAntiAlias(true);
            paint4.setTypeface(getTypeface());
            paint4.setTextSize(getTextSize());
        }
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
        paint3.setStyle(Paint.Style.FILL);
    }

    public static final LinearGradient r(float f2, int[] iArr) {
        if (iArr != null) {
            if (iArr.length == 0) {
                iArr = null;
            }
            if (iArr != null) {
                return new LinearGradient(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, f2, iArr.length == 1 ? new int[]{iArr[0], iArr[0]} : iArr, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        return null;
    }

    private final void setFillGradient(int[] colorList) {
        this.f81519m = colorList;
        q(getWidth(), getHeight());
        invalidate();
    }

    private final void setInnerStrokeGradient(int[] colorList) {
        this.f81518l = colorList;
        q(getWidth(), getHeight());
        invalidate();
    }

    private final void setNumber(String number) {
        Integer numValueOf = number != null ? Integer.valueOf(number.length()) : null;
        ArrayList arrayList = this.n;
        if ((numValueOf != null && numValueOf.intValue() == 1) || numValueOf == null || numValueOf.intValue() != 2) {
            this.o = false;
            arrayList.clear();
            invalidate();
            setText(number);
        } else {
            setOverlappingChars(new a(String.valueOf(number.charAt(0)), b.DEFAULT_ASPECT_RATIO), new a(String.valueOf(number.charAt(1)), (number.charAt(1) == '1' ? 15 : 25) * getResources().getDisplayMetrics().density * (-1.0f)));
        }
        requestLayout();
        invalidate();
    }

    private final void setOuterStrokeGradient(int[] colorList) {
        this.f81517k = colorList;
        q(getWidth(), getHeight());
        invalidate();
    }

    private final void setOverlappingChars(a... chars) {
        ArrayList arrayList = this.n;
        arrayList.clear();
        f0.v(arrayList, chars);
        this.o = true;
        invalidate();
    }

    public final in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a getModel() {
        return this.model;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        s();
        boolean z = this.o;
        Paint paint = this.f81515i;
        Paint paint2 = this.f81514h;
        Rect rect = this.q;
        int i2 = 0;
        Paint paint3 = this.f81516j;
        if (z) {
            ArrayList arrayList = this.n;
            if (!arrayList.isEmpty()) {
                paint3.getTextBounds("0", 0, 1, rect);
                float fHeight = (rect.height() + getHeight()) / 2.0f;
                float width = getWidth() / 2.0f;
                int size = arrayList.size();
                while (i2 < size) {
                    a aVar = (a) arrayList.get(i2);
                    float f2 = i2 == 0 ? aVar.b + b.DEFAULT_ASPECT_RATIO : aVar.b + width;
                    aVar.getClass();
                    float f3 = b.DEFAULT_ASPECT_RATIO + fHeight;
                    int iSave = canvas.save();
                    canvas.scale(1.0f, 1.0f, f2, f3);
                    try {
                        String str = aVar.f81520a;
                        canvas.drawText(str, f2, f3, paint2);
                        canvas.drawText(str, f2, f3, paint);
                        canvas.drawText(str, f2, f3, paint3);
                        canvas.restoreToCount(iSave);
                        i2++;
                    } catch (Throwable th) {
                        canvas.restoreToCount(iSave);
                        throw th;
                    }
                }
                return;
            }
        }
        String str2 = this.r;
        if (str2.length() == 0) {
            return;
        }
        paint3.getTextBounds(str2, 0, str2.length(), rect);
        float width2 = (getWidth() - paint3.measureText(str2)) / 2.0f;
        float fHeight2 = (rect.height() + getHeight()) / 2.0f;
        canvas.drawText(str2, width2, fHeight2, paint2);
        canvas.drawText(str2, width2, fHeight2, paint);
        canvas.drawText(str2, width2, fHeight2, paint3);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a aVar = this.model;
        String str = aVar != null ? aVar.f81507a : "";
        s();
        int length = str.length();
        Paint paint = this.f81516j;
        Rect rect = this.q;
        paint.getTextBounds(str, 0, length, rect);
        int iWidth = rect.width();
        Paint paint2 = this.f81514h;
        float strokeWidth = paint2.getStrokeWidth();
        Paint paint3 = this.f81515i;
        setMeasuredDimension(View.resolveSize(iWidth + ((int) (paint3.getStrokeWidth() + strokeWidth)), i2), View.resolveSize(rect.height() + ((int) (paint3.getStrokeWidth() + paint2.getStrokeWidth())), i3));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        q(i2, i3);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        String string;
        super.onTextChanged(charSequence, i2, i3, i4);
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        this.r = string;
    }

    public final void q(int i2, int i3) {
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        float f2 = i3;
        this.f81514h.setShader(r(f2, this.f81517k));
        this.f81515i.setShader(r(f2, this.f81518l));
        this.f81516j.setShader(r(f2, this.f81519m));
    }

    public final void s() {
        Typeface typeface = getTypeface();
        float textSize = getTextSize();
        if (this.s == typeface && this.t == textSize) {
            return;
        }
        Paint paint = this.f81514h;
        paint.setTypeface(typeface);
        Paint paint2 = this.f81515i;
        paint2.setTypeface(typeface);
        Paint paint3 = this.f81516j;
        paint3.setTypeface(typeface);
        paint.setTextSize(textSize);
        paint2.setTextSize(textSize);
        paint3.setTextSize(textSize);
        this.s = typeface;
        this.t = textSize;
    }

    public void setDataModel(in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a model) {
        int[] iArrD0;
        int[] iArrD1;
        int[] iArrD2;
        this.model = model;
        if (model == null) {
            return;
        }
        setNumber(model.f81507a);
        Integer num = model.f81508c;
        int iIntValue = num != null ? num.intValue() : 2;
        Integer num2 = model.f81509d;
        int iIntValue2 = num2 != null ? num2.intValue() : 2;
        float f2 = getResources().getDisplayMetrics().density;
        this.f81514h.setStrokeWidth(iIntValue * f2);
        this.f81515i.setStrokeWidth(iIntValue2 * f2);
        invalidate();
        List list = model.f81510e;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(c.N((String) it.next(), 0)));
            }
            iArrD0 = CollectionsKt.D0(arrayList);
        } else {
            iArrD0 = new int[0];
        }
        setOuterStrokeGradient(iArrD0);
        List list3 = model.f81511f;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(c.N((String) it2.next(), 0)));
            }
            iArrD1 = CollectionsKt.D0(arrayList2);
        } else {
            iArrD1 = new int[0];
        }
        setInnerStrokeGradient(iArrD1);
        List list5 = model.f81512g;
        if (list5 != null) {
            List list6 = list5;
            ArrayList arrayList3 = new ArrayList(b0.q(list6, 10));
            Iterator it3 = list6.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Integer.valueOf(c.N((String) it3.next(), 0)));
            }
            iArrD2 = CollectionsKt.D0(arrayList3);
        } else {
            iArrD2 = new int[0];
        }
        setFillGradient(iArrD2);
    }

    public final void setModel(in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a aVar) {
        this.model = aVar;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.positionrankingwidget.datamodel.a m393getDataModel() {
        return this.model;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PositionRankingWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PositionRankingWidget(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PositionRankingWidget(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
