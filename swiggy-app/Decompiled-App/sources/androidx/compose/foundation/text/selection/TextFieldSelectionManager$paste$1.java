package androidx.compose.foundation.text.selection;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import androidx.compose.foundation.text.HandleState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$paste$1", f = "TextFieldSelectionManager.kt", l = {928, 928}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TextFieldSelectionManager$paste$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5109a;
    public final /* synthetic */ p0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$paste$1(p0 p0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TextFieldSelectionManager$paste$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionManager$paste$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x02a2, code lost:
    
        if (r0 == r1) goto L143;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [androidx.compose.ui.text.font.p] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [androidx.compose.ui.text.font.q] */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v11 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v11 */
    /* JADX WARN: Type inference failed for: r29v12 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [androidx.compose.ui.text.style.a] */
    /* JADX WARN: Type inference failed for: r32v10 */
    /* JADX WARN: Type inference failed for: r32v11 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r32v5 */
    /* JADX WARN: Type inference failed for: r32v6 */
    /* JADX WARN: Type inference failed for: r32v7 */
    /* JADX WARN: Type inference failed for: r32v8 */
    /* JADX WARN: Type inference failed for: r32v9 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [androidx.compose.ui.text.style.o] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1, types: [androidx.compose.ui.text.style.k] */
    /* JADX WARN: Type inference failed for: r37v10 */
    /* JADX WARN: Type inference failed for: r37v11 */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r37v5 */
    /* JADX WARN: Type inference failed for: r37v6 */
    /* JADX WARN: Type inference failed for: r37v7 */
    /* JADX WARN: Type inference failed for: r37v8 */
    /* JADX WARN: Type inference failed for: r37v9 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [androidx.compose.ui.graphics.y0] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a1Var;
        Object hVar;
        CharSequence text;
        CharSequence charSequence;
        byte b;
        byte b2;
        byte b3;
        ?? qVar;
        ?? aVar;
        ?? string;
        ?? kVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5109a;
        androidx.compose.ui.text.font.t tVar = null;
        p0 p0Var = this.b;
        byte b4 = 2;
        byte b5 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.ui.platform.b1 b1Var = p0Var.f5198g;
            if (b1Var != null) {
                this.f5109a = 1;
                ClipData primaryClip = ((androidx.compose.ui.platform.i) b1Var).f8056a.a().getPrimaryClip();
                a1Var = primaryClip != null ? new androidx.compose.ui.platform.a1(primaryClip) : null;
                if (a1Var != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
            a1Var = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            hVar = obj;
        }
        androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) hVar;
        if (hVar2 != null) {
            if (p0Var.k()) {
                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d(com.google.android.play.core.appupdate.b.p0(p0Var.o(), p0Var.o().f8540a.b.length()));
                dVar.b(hVar2);
                androidx.compose.ui.text.h hVarJ = dVar.j();
                androidx.compose.ui.text.h hVarO0 = com.google.android.play.core.appupdate.b.o0(p0Var.o(), p0Var.o().f8540a.b.length());
                androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d(hVarJ);
                dVar2.b(hVarO0);
                androidx.compose.ui.text.h hVarJ2 = dVar2.j();
                int length = hVar2.b.length() + androidx.compose.ui.text.a1.f(p0Var.o().b);
                p0Var.f5194c.invoke(p0.e(hVarJ2, com.facebook.appevents.j.e(length, length)));
                p0Var.r(HandleState.None);
                p0Var.f5193a.f5042e = true;
            }
            return Unit.f87273a;
        }
        return Unit.f87273a;
        androidx.compose.ui.platform.a1 a1Var2 = (androidx.compose.ui.platform.a1) a1Var;
        if (a1Var2 != null) {
            this.f5109a = 2;
            byte b6 = 0;
            ClipData.Item itemAt = a1Var2.f7994a.getItemAt(0);
            if (itemAt == null || (text = itemAt.getText()) == null) {
                hVar = null;
            } else if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                ArrayList arrayList = new ArrayList();
                annotationArr.getClass();
                int length2 = annotationArr.length - 1;
                if (length2 >= 0) {
                    int i3 = 0;
                    while (true) {
                        Annotation annotation = annotationArr[i3];
                        if (Intrinsics.e(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                            int spanStart = spanned.getSpanStart(annotation);
                            int spanEnd = spanned.getSpanEnd(annotation);
                            i.c cVar = new i.c(annotation.getValue());
                            Parcel parcel = (Parcel) cVar.b;
                            b = b6;
                            androidx.compose.ui.text.font.t tVar2 = tVar;
                            ?? pVar = tVar2;
                            ?? r27 = pVar;
                            ?? r29 = r27;
                            ?? r32 = r29;
                            ?? oVar = r32;
                            ?? r37 = oVar;
                            ?? y0Var = r37;
                            long jY = androidx.compose.ui.graphics.a0.f7015k;
                            long jY2 = jY;
                            long jZ = androidx.compose.ui.unit.o.f8739c;
                            long jZ2 = jZ;
                            while (true) {
                                if (parcel.dataAvail() > b5) {
                                    byte b7 = parcel.readByte();
                                    if (b7 == b5) {
                                        if (parcel.dataAvail() >= 8) {
                                            jY = cVar.y();
                                            r27 = r27;
                                            r29 = r29;
                                            r32 = r32;
                                        }
                                    } else if (b7 == b4) {
                                        if (parcel.dataAvail() >= 5) {
                                            jZ = cVar.z();
                                            r27 = r27;
                                            r29 = r29;
                                            r32 = r32;
                                        }
                                    } else if (b7 == 3) {
                                        if (parcel.dataAvail() >= 4) {
                                            tVar2 = new androidx.compose.ui.text.font.t(parcel.readInt());
                                            pVar = pVar;
                                            oVar = oVar;
                                            b4 = 2;
                                        }
                                    } else if (b7 == 4) {
                                        if (parcel.dataAvail() >= b5) {
                                            byte b8 = parcel.readByte();
                                            pVar = new androidx.compose.ui.text.font.p((b8 != 0 && b8 == b5) ? b5 : b);
                                            oVar = oVar;
                                            b4 = 2;
                                        }
                                    } else if (b7 != 5) {
                                        b2 = 2;
                                        if (b7 == 6) {
                                            qVar = r27;
                                            string = parcel.readString();
                                            aVar = r32;
                                        } else if (b7 == 7) {
                                            if (parcel.dataAvail() >= 5) {
                                                jZ2 = cVar.z();
                                                qVar = r27;
                                                string = r29;
                                                aVar = r32;
                                            }
                                        } else if (b7 == 8) {
                                            if (parcel.dataAvail() >= 4) {
                                                aVar = new androidx.compose.ui.text.style.a(parcel.readFloat());
                                                qVar = r27;
                                                string = r29;
                                            }
                                        } else if (b7 == 9) {
                                            if (parcel.dataAvail() >= 8) {
                                                oVar = new androidx.compose.ui.text.style.o(parcel.readFloat(), parcel.readFloat());
                                                pVar = pVar;
                                                b4 = 2;
                                            }
                                        } else if (b7 != 10) {
                                            if (b7 != 11) {
                                                charSequence = text;
                                                kVar = r37;
                                                if (b7 == 12) {
                                                    if (parcel.dataAvail() < 20) {
                                                        break;
                                                    }
                                                    text = charSequence;
                                                    y0Var = new androidx.compose.ui.graphics.y0(parcel.readFloat(), cVar.y(), (((long) Float.floatToRawIntBits(parcel.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcel.readFloat())) & 4294967295L));
                                                    r37 = r37;
                                                }
                                                b4 = 2;
                                                b5 = 1;
                                            } else if (parcel.dataAvail() >= 4) {
                                                int i4 = parcel.readInt();
                                                byte b9 = (i4 & 2) != 0 ? b5 : b;
                                                byte b10 = (i4 & 1) != 0 ? b5 : b;
                                                androidx.compose.ui.text.style.k kVar2 = androidx.compose.ui.text.style.k.f8661d;
                                                androidx.compose.ui.text.style.k kVar3 = androidx.compose.ui.text.style.k.f8660c;
                                                if (b9 == 0 || b10 == 0) {
                                                    charSequence = text;
                                                    if (b9 != 0) {
                                                        kVar = kVar2;
                                                    } else {
                                                        kVar = b10 != 0 ? kVar3 : androidx.compose.ui.text.style.k.b;
                                                    }
                                                } else {
                                                    List listJ = kotlin.collections.a0.j(kVar2, kVar3);
                                                    Integer numValueOf = Integer.valueOf(b);
                                                    int size = listJ.size();
                                                    int i5 = b;
                                                    while (i5 < size) {
                                                        numValueOf = Integer.valueOf(((androidx.compose.ui.text.style.k) listJ.get(i5)).f8662a | numValueOf.intValue());
                                                        i5++;
                                                        text = text;
                                                    }
                                                    charSequence = text;
                                                    kVar = new androidx.compose.ui.text.style.k(numValueOf.intValue());
                                                }
                                            }
                                            text = charSequence;
                                            r37 = kVar;
                                            y0Var = y0Var;
                                            b4 = 2;
                                            b5 = 1;
                                        } else if (parcel.dataAvail() >= 8) {
                                            jY2 = cVar.y();
                                            pVar = pVar;
                                            oVar = oVar;
                                            b4 = 2;
                                        }
                                        b4 = b2;
                                        r27 = qVar;
                                        r29 = string;
                                        r32 = aVar;
                                    } else if (parcel.dataAvail() >= b5) {
                                        byte b11 = parcel.readByte();
                                        if (b11 == 0) {
                                            b3 = b;
                                        } else if (b11 == b5) {
                                            b3 = 65535;
                                        } else {
                                            if (b11 == 3) {
                                                b3 = 2;
                                            } else {
                                                b2 = 2;
                                                b3 = b11 == 2 ? b5 : b;
                                            }
                                            qVar = new androidx.compose.ui.text.font.q(b3);
                                            string = r29;
                                            aVar = r32;
                                            b4 = b2;
                                            r27 = qVar;
                                            r29 = string;
                                            r32 = aVar;
                                        }
                                        b2 = 2;
                                        qVar = new androidx.compose.ui.text.font.q(b3);
                                        string = r29;
                                        aVar = r32;
                                        b4 = b2;
                                        r27 = qVar;
                                        r29 = string;
                                        r32 = aVar;
                                    }
                                }
                                charSequence = text;
                                break;
                            }
                            arrayList.add(new androidx.compose.ui.text.f(new androidx.compose.ui.text.s0(jY, jZ, tVar2, pVar, r27, null, r29, jZ2, r32, oVar, null, jY2, r37, y0Var, 49152), spanStart, spanEnd));
                        } else {
                            charSequence = text;
                            b = b6;
                        }
                        if (i3 == length2) {
                            break;
                        }
                        i3++;
                        b6 = b;
                        text = charSequence;
                        tVar = null;
                        b4 = 2;
                        b5 = 1;
                    }
                } else {
                    charSequence = text;
                }
                hVar = new androidx.compose.ui.text.h(charSequence.toString(), arrayList, EmptyList.f87280a);
            } else {
                hVar = new androidx.compose.ui.text.h(text.toString());
            }
        }
        return Unit.f87273a;
    }
}
