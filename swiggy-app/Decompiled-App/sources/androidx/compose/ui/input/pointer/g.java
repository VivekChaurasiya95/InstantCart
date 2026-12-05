package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7521a;
    public final SparseLongArray b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f7522c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f7523d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.u f7524e = new androidx.collection.u((Object) null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7525f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7526g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.geometry.b f7529j;

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j2 = this.f7521a;
                this.f7521a = 1 + j2;
                sparseLongArray.put(pointerId, j2);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j3 = this.f7521a;
            this.f7521a = 1 + j3;
            sparseLongArray.put(pointerId2, j3);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f7522c.put(pointerId2, true);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f7525f && source == this.f7526g) {
            return;
        }
        this.f7525f = toolType;
        this.f7526g = source;
        this.f7522c.clear();
        this.b.clear();
    }

    public final in.swiggy.android.mndutils.n c(MotionEvent motionEvent, androidx.compose.ui.platform.u uVar) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f7522c;
        if (actionMasked == 3 || actionMasked == 4) {
            this.b.clear();
            sparseBooleanArray.clear();
            this.f7527h = false;
            this.f7528i = false;
            this.f7529j = null;
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList = this.f7523d;
        arrayList.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z3 = Build.VERSION.SDK_INT >= 34 && (motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5);
            boolean z4 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584));
            if (z3 || z4) {
                this.f7527h = true;
            }
        }
        if (Build.VERSION.SDK_INT < 34 || motionEvent.getClassification() != 3) {
            this.f7528i = false;
            int pointerCount = motionEvent.getPointerCount();
            int i2 = 0;
            while (i2 < pointerCount) {
                arrayList.add(d(uVar, motionEvent, null, i2, (z || i2 == actionIndex || (z2 && motionEvent.getButtonState() == 0)) ? false : true));
                i2++;
            }
        } else {
            this.f7528i = true;
            if (motionEvent.getActionMasked() == 0) {
                this.f7529j = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(motionEvent.getRawX(0))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY(0))) & 4294967295L));
            }
            arrayList.add(d(uVar, motionEvent, this.f7529j, 0, false));
        }
        if (motionEvent.getActionMasked() == 1) {
            this.f7527h = false;
            this.f7528i = false;
            this.f7529j = null;
        }
        e(motionEvent);
        motionEvent.getEventTime();
        return new in.swiggy.android.mndutils.n(arrayList, motionEvent, false, 3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x0164  */
    /* JADX WARN: Code duplicated, block: B:64:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f A[EDGE_INSN: B:84:0x016f->B:62:0x016f BREAK  A[LOOP:0: B:43:0x00d7->B:61:0x0166], SYNTHETIC] */
    public final s d(androidx.compose.ui.platform.u uVar, MotionEvent motionEvent, androidx.compose.ui.geometry.b bVar, int i2, boolean z) {
        long jValueAt;
        char c2;
        long j2;
        long jT;
        long j3;
        long jG;
        int toolType;
        int i3;
        int historySize;
        char c3;
        int i4;
        long jFloatToRawIntBits;
        float fFloatValue;
        long jFloatToRawIntBits2;
        int i5;
        Float fValueOf;
        float historicalX;
        int i6;
        int pointerId = motionEvent.getPointerId(i2);
        SparseLongArray sparseLongArray = this.b;
        int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = sparseLongArray.valueAt(iIndexOfKey);
        } else {
            long j4 = this.f7521a;
            this.f7521a = 1 + j4;
            sparseLongArray.put(pointerId, j4);
            jValueAt = j4;
        }
        float pressure = motionEvent.getPressure(i2);
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(motionEvent.getY(i2))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i2))) << 32);
        if (i2 != 0) {
            c2 = ' ';
            j2 = 4294967295L;
            if (Build.VERSION.SDK_INT >= 29) {
                jT = bVar != null ? bVar.f6991a : androidx.camera.camera2.internal.compat.a.u(motionEvent, i2);
                jG = uVar.G(jT);
            } else {
                jT = uVar.t(jFloatToRawIntBits3);
                j3 = jFloatToRawIntBits3;
            }
            toolType = motionEvent.getToolType(i2);
            if (toolType != 0) {
                i6 = 2;
                if (toolType == 1) {
                    i3 = ((!motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.f7527h || this.f7528i)) ? i6 : 1;
                } else if (toolType != 2) {
                    if (toolType != 3) {
                        i6 = 4;
                        if (toolType != 4) {
                            i3 = 0;
                        }
                    }
                } else {
                    i3 = 3;
                }
            } else {
                i3 = 0;
            }
            ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            c3 = c2;
            i4 = 0;
            while (true) {
                jFloatToRawIntBits = 0;
                fFloatValue = 1.0f;
                if (i4 < historySize) {
                    break;
                }
                historicalX = motionEvent.getHistoricalX(i2, i4);
                float historicalY = motionEvent.getHistoricalY(i2, i4);
                if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                    long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(historicalX)) << c3) | (((long) Float.floatToRawIntBits(historicalY)) & j2);
                    long historicalEventTime = motionEvent.getHistoricalEventTime(i4);
                    float historicalAxisValue = motionEvent.getHistoricalAxisValue(52, i2, i4);
                    fValueOf = historicalAxisValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(historicalAxisValue) : null;
                    float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                    if (Build.VERSION.SDK_INT >= 29 && motionEvent.getClassification() == 3) {
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i2, i4))) << c3) | (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i2, i4))) & j2);
                    }
                    arrayList.add(new b(historicalEventTime, jFloatToRawIntBits4, fFloatValue2, jFloatToRawIntBits, jFloatToRawIntBits4));
                }
                i4++;
                historySize = historySize;
            }
            if (motionEvent.getActionMasked() == 8) {
                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c3) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & j2);
            } else {
                jFloatToRawIntBits2 = 0;
            }
            i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29 && motionEvent.getClassification() == 5) {
                float axisValue = motionEvent.getAxisValue(52, i2);
                fValueOf = axisValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(axisValue) : null;
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                }
            }
            float f2 = fFloatValue;
            if (i5 < 29 && motionEvent.getClassification() == 3) {
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(50, i2))) << c3) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(51, i2))) & j2);
            }
            return new s(jValueAt, motionEvent.getEventTime(), jT, j3, z, pressure, i3, this.f7522c.get(motionEvent.getPointerId(i2), false), arrayList, jFloatToRawIntBits2, f2, jFloatToRawIntBits, jFloatToRawIntBits3);
        }
        if (bVar != null) {
            jT = bVar.f6991a;
            c2 = ' ';
            j2 = 4294967295L;
        } else {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            long jFloatToRawIntBits5 = Float.floatToRawIntBits(rawX);
            int iFloatToRawIntBits = Float.floatToRawIntBits(rawY);
            c2 = ' ';
            j2 = 4294967295L;
            jT = (jFloatToRawIntBits5 << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
        }
        jG = uVar.G(jT);
        j3 = jG;
        toolType = motionEvent.getToolType(i2);
        if (toolType != 0) {
            i6 = 2;
            if (toolType == 1) {
                if (toolType != 2) {
                    if (toolType != 3) {
                        i6 = 4;
                        if (toolType != 4) {
                            i3 = 0;
                        }
                    }
                } else {
                    i3 = 3;
                }
            } else if (motionEvent.isFromSource(8194)) {
            }
        } else {
            i3 = 0;
        }
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        c3 = c2;
        i4 = 0;
        while (true) {
            jFloatToRawIntBits = 0;
            fFloatValue = 1.0f;
            if (i4 < historySize) {
                break;
                break;
            }
            historicalX = motionEvent.getHistoricalX(i2, i4);
            float historicalY2 = motionEvent.getHistoricalY(i2, i4);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040) {
            }
            i4++;
            historySize = historySize;
        }
        if (motionEvent.getActionMasked() == 8) {
            jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c3) | (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & j2);
        } else {
            jFloatToRawIntBits2 = 0;
        }
        i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            float axisValue2 = motionEvent.getAxisValue(52, i2);
            if (axisValue2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            }
        }
        float f3 = fFloatValue;
        if (i5 < 29) {
        }
        return new s(jValueAt, motionEvent.getEventTime(), jT, j3, z, pressure, i3, this.f7522c.get(motionEvent.getPointerId(i2), false), arrayList2, jFloatToRawIntBits2, f3, jFloatToRawIntBits, jFloatToRawIntBits3);
    }

    public final void e(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f7522c;
        SparseLongArray sparseLongArray = this.b;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i2) == iKeyAt) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
    }
}
