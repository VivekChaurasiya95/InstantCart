package org.jetbrains.compose.resources.vector;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.graphics.vector.e;
import androidx.compose.ui.graphics.vector.n0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import com.payu.crashlogger.request.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.f0;
import kotlin.io.o;
import kotlin.sequences.f;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import kotlinx.datetime.internal.format.parser.k;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    public static final org.jetbrains.compose.resources.vector.xmldom.a a(org.jetbrains.compose.resources.vector.xmldom.a aVar, String str) {
        String strLookupPrefix = ((Node) aVar.f85741a).lookupPrefix("http://schemas.android.com/apk/res/android");
        strLookupPrefix.getClass();
        Object obj = null;
        f fVar = new f(s.f(new o(new XmlVectorParserKt$childrenSequence$1(aVar, null), 1), b.b));
        while (fVar.hasNext()) {
            Object next = fVar.next();
            org.jetbrains.compose.resources.vector.xmldom.a aVar2 = (org.jetbrains.compose.resources.vector.xmldom.a) next;
            String namespaceURI = ((Node) aVar2.f85741a).getNamespaceURI();
            namespaceURI.getClass();
            if (namespaceURI.equals("http://schemas.android.com/aapt")) {
                String localName = ((Node) aVar2.f85741a).getLocalName();
                localName.getClass();
                if (localName.equals("attr")) {
                    String attribute = aVar2.b.getAttribute("name");
                    attribute.getClass();
                    if (attribute.equals(strLookupPrefix + ":" + str)) {
                        obj = next;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return (org.jetbrains.compose.resources.vector.xmldom.a) obj;
    }

    public static final String b(org.jetbrains.compose.resources.vector.xmldom.a aVar, String str) {
        aVar.getClass();
        String attributeNS = aVar.b.getAttributeNS("http://schemas.android.com/apk/res/android", str);
        attributeNS.getClass();
        if (StringsKt.T(attributeNS)) {
            return null;
        }
        return attributeNS;
    }

    public static final Pair[] c(org.jetbrains.compose.resources.vector.xmldom.a aVar) {
        List listO = s.o(s.f(s.f(new o(new XmlVectorParserKt$childrenSequence$1(aVar, null), 1), b.f90146c), new k(5)));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : listO) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            org.jetbrains.compose.resources.vector.xmldom.a aVar2 = (org.jetbrains.compose.resources.vector.xmldom.a) obj;
            float f2 = i2;
            int i4 = a0.i(listO);
            if (i4 < 1) {
                i4 = 1;
            }
            float f3 = f2 / i4;
            String strB = b(aVar2, "offset");
            if (strB != null) {
                f3 = Float.parseFloat(strB);
            }
            String strB2 = b(aVar2, "color");
            Pair pair = strB2 != null ? new Pair(Float.valueOf(f3), new androidx.compose.ui.graphics.a0(i0.b(a.d(strB2)))) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
            i2 = i3;
        }
        if (arrayList.isEmpty()) {
            String strB3 = b(aVar, "startColor");
            Integer numValueOf = strB3 != null ? Integer.valueOf(a.d(strB3)) : null;
            String strB4 = b(aVar, "centerColor");
            Integer numValueOf2 = strB4 != null ? Integer.valueOf(a.d(strB4)) : null;
            String strB5 = b(aVar, "endColor");
            Integer numValueOf3 = strB5 != null ? Integer.valueOf(a.d(strB5)) : null;
            if (numValueOf != null) {
                arrayList.add(new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(i0.b(numValueOf.intValue()))));
            }
            if (numValueOf2 != null) {
                arrayList.add(new Pair(Float.valueOf(0.5f), new androidx.compose.ui.graphics.a0(i0.b(numValueOf2.intValue()))));
            }
            if (numValueOf3 != null) {
                arrayList.add(new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(i0.b(numValueOf3.intValue()))));
            }
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    public static final x0 d(org.jetbrains.compose.resources.vector.xmldom.a aVar) {
        Object next;
        String strB;
        String nodeName;
        f fVar = new f(s.f(new o(new XmlVectorParserKt$childrenSequence$1(aVar, null), 1), b.f90147d));
        do {
            if (!fVar.hasNext()) {
                next = null;
                break;
            }
            next = fVar.next();
            nodeName = ((Node) ((org.jetbrains.compose.resources.vector.xmldom.a) next).f85741a).getNodeName();
            nodeName.getClass();
        } while (!nodeName.equals("gradient"));
        org.jetbrains.compose.resources.vector.xmldom.a aVar2 = (org.jetbrains.compose.resources.vector.xmldom.a) next;
        if (aVar2 != null && (strB = b(aVar2, "type")) != null) {
            int iHashCode = strB.hashCode();
            int i2 = 0;
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (iHashCode != -1102672091) {
                if (iHashCode != -938579425) {
                    if (iHashCode == 109850348 && strB.equals("sweep")) {
                        Pair[] pairArrC = c(aVar2);
                        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrC, pairArrC.length);
                        String strB2 = b(aVar2, "centerX");
                        float f3 = strB2 != null ? Float.parseFloat(strB2) : 0.0f;
                        String strB3 = b(aVar2, "centerY");
                        if (strB3 != null) {
                            f2 = Float.parseFloat(strB3);
                        }
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        ArrayList arrayList = new ArrayList(pairArr.length);
                        for (Pair pair : pairArr) {
                            arrayList.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pair.b).f7017a));
                        }
                        int length = pairArr.length;
                        ArrayList arrayList2 = new ArrayList(length);
                        while (i2 < length) {
                            arrayList2.add(Float.valueOf(((Number) pairArr[i2].f87263a).floatValue()));
                            i2++;
                        }
                        return new e1(jFloatToRawIntBits, arrayList, arrayList2);
                    }
                } else if (strB.equals("radial")) {
                    Pair[] pairArrC2 = c(aVar2);
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArrC2, pairArrC2.length);
                    String strB4 = b(aVar2, "centerX");
                    float f4 = strB4 != null ? Float.parseFloat(strB4) : 0.0f;
                    String strB5 = b(aVar2, "centerY");
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(strB5 != null ? Float.parseFloat(strB5) : 0.0f)) & 4294967295L);
                    String strB6 = b(aVar2, "gradientRadius");
                    if (strB6 != null) {
                        f2 = Float.parseFloat(strB6);
                    }
                    float f5 = f2;
                    String strB7 = b(aVar2, "tileMode");
                    int iF = strB7 != null ? a.f(strB7) : 0;
                    ArrayList arrayList3 = new ArrayList(pairArr2.length);
                    for (Pair pair2 : pairArr2) {
                        arrayList3.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pair2.b).f7017a));
                    }
                    int length2 = pairArr2.length;
                    ArrayList arrayList4 = new ArrayList(length2);
                    while (i2 < length2) {
                        arrayList4.add(Float.valueOf(((Number) pairArr2[i2].f87263a).floatValue()));
                        i2++;
                    }
                    return new t0(arrayList3, arrayList4, jFloatToRawIntBits2, f5, iF);
                }
            } else if (strB.equals("linear")) {
                Pair[] pairArrC3 = c(aVar2);
                Pair[] pairArr3 = (Pair[]) Arrays.copyOf(pairArrC3, pairArrC3.length);
                String strB8 = b(aVar2, "startX");
                float f6 = strB8 != null ? Float.parseFloat(strB8) : 0.0f;
                String strB9 = b(aVar2, "startY");
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(strB9 != null ? Float.parseFloat(strB9) : 0.0f)) & 4294967295L);
                String strB10 = b(aVar2, "endX");
                float f7 = strB10 != null ? Float.parseFloat(strB10) : 0.0f;
                String strB11 = b(aVar2, "endY");
                if (strB11 != null) {
                    f2 = Float.parseFloat(strB11);
                }
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f7)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f2)));
                String strB12 = b(aVar2, "tileMode");
                int iF2 = strB12 != null ? a.f(strB12) : 0;
                ArrayList arrayList5 = new ArrayList(pairArr3.length);
                for (Pair pair3 : pairArr3) {
                    arrayList5.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pair3.b).f7017a));
                }
                int length3 = pairArr3.length;
                ArrayList arrayList6 = new ArrayList(length3);
                while (i2 < length3) {
                    arrayList6.add(Float.valueOf(((Number) pairArr3[i2].f87263a).floatValue()));
                    i2++;
                }
                return new m0(iF2, jFloatToRawIntBits3, jFloatToRawIntBits4, arrayList6, arrayList5);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:102:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0201  */
    /* JADX WARN: Code duplicated, block: B:120:0x020a  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0211  */
    /* JADX WARN: Code duplicated, block: B:126:0x0219  */
    /* JADX WARN: Code duplicated, block: B:129:0x0222  */
    /* JADX WARN: Code duplicated, block: B:131:0x022a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0240  */
    /* JADX WARN: Code duplicated, block: B:138:0x0247  */
    /* JADX WARN: Code duplicated, block: B:141:0x0251  */
    /* JADX WARN: Code duplicated, block: B:142:0x0258  */
    /* JADX WARN: Code duplicated, block: B:145:0x0262  */
    /* JADX WARN: Code duplicated, block: B:148:0x0270  */
    /* JADX WARN: Code duplicated, block: B:151:0x027a  */
    /* JADX WARN: Code duplicated, block: B:171:0x01ed A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x022e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0161  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x0172  */
    /* JADX WARN: Code duplicated, block: B:84:0x0182  */
    /* JADX WARN: Code duplicated, block: B:86:0x0188  */
    /* JADX WARN: Code duplicated, block: B:87:0x018d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0197  */
    /* JADX WARN: Code duplicated, block: B:91:0x019e  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01af  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bf  */
    public static final void e(org.jetbrains.compose.resources.vector.xmldom.a aVar, e eVar, i iVar) {
        BuildContext$Group buildContext$Group;
        int i2;
        w wVar;
        w wVarD;
        String strB;
        float f2;
        String strB2;
        org.jetbrains.compose.resources.vector.xmldom.a aVarA;
        w wVar2;
        w wVarD2;
        String strB3;
        float f3;
        String strB4;
        float f4;
        String strB5;
        int i3;
        String strB6;
        String strB7;
        float f5;
        String strB8;
        float f6;
        String strB9;
        int iHashCode;
        int iHashCode2;
        int i4;
        int i5;
        ArrayList arrayList = iVar.f25131a;
        f fVar = new f(s.f(new o(new XmlVectorParserKt$childrenSequence$1(aVar, null), 1), b.f90148e));
        while (fVar.hasNext()) {
            org.jetbrains.compose.resources.vector.xmldom.a aVar2 = (org.jetbrains.compose.resources.vector.xmldom.a) fVar.next();
            String nodeName = ((Node) aVar2.f85741a).getNodeName();
            nodeName.getClass();
            int iHashCode3 = nodeName.hashCode();
            if (iHashCode3 != -1649314686) {
                float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (iHashCode3 != 3433509) {
                    if (iHashCode3 == 98629247 && nodeName.equals("group")) {
                        String strB10 = b(aVar2, "name");
                        String str = strB10 == null ? "" : strB10;
                        String strB11 = b(aVar2, "rotation");
                        float f8 = strB11 != null ? Float.parseFloat(strB11) : 0.0f;
                        String strB12 = b(aVar2, "pivotX");
                        float f9 = strB12 != null ? Float.parseFloat(strB12) : 0.0f;
                        String strB13 = b(aVar2, "pivotY");
                        float f10 = strB13 != null ? Float.parseFloat(strB13) : 0.0f;
                        String strB14 = b(aVar2, "scaleX");
                        float f11 = strB14 != null ? Float.parseFloat(strB14) : 1.0f;
                        String strB15 = b(aVar2, "scaleY");
                        float f12 = strB15 != null ? Float.parseFloat(strB15) : 1.0f;
                        String strB16 = b(aVar2, "translateX");
                        float f13 = strB16 != null ? Float.parseFloat(strB16) : 0.0f;
                        String strB17 = b(aVar2, "translateY");
                        if (strB17 != null) {
                            f7 = Float.parseFloat(strB17);
                        }
                        eVar.a(str, f8, f9, f10, f11, f12, f13, f7, androidx.compose.ui.graphics.vector.i0.f7348a);
                        arrayList.add(BuildContext$Group.Real);
                        e(aVar2, eVar, iVar);
                        do {
                            buildContext$Group = (BuildContext$Group) f0.D(arrayList);
                            eVar.d();
                        } while (buildContext$Group == BuildContext$Group.Virtual);
                    }
                } else if (nodeName.equals("path")) {
                    List listA = androidx.compose.ui.graphics.vector.i0.a(b(aVar2, "pathData"));
                    String strB18 = b(aVar2, "fillType");
                    int i6 = 0;
                    if (strB18 != null) {
                        if (strB18.equals("nonZero")) {
                            i5 = 0;
                        } else {
                            if (!strB18.equals("evenOdd")) {
                                kotlinx.io.a.y("unknown fillType: ".concat(strB18));
                                return;
                            }
                            i5 = 1;
                        }
                        i2 = i5;
                    } else {
                        i2 = 0;
                    }
                    String strB19 = b(aVar2, "name");
                    String str2 = strB19 == null ? "" : strB19;
                    String strB20 = b(aVar2, "fillColor");
                    if (strB20 != null) {
                        wVarD = new b1(i0.b(a.d(strB20)));
                    } else {
                        org.jetbrains.compose.resources.vector.xmldom.a aVarA2 = a(aVar2, "fillColor");
                        if (aVarA2 != null) {
                            wVarD = d(aVarA2);
                        } else {
                            wVar = null;
                        }
                        strB = b(aVar2, "fillAlpha");
                        if (strB != null) {
                            f2 = Float.parseFloat(strB);
                        } else {
                            f2 = 1.0f;
                        }
                        strB2 = b(aVar2, "strokeColor");
                        if (strB2 != null) {
                            wVarD2 = new b1(i0.b(a.d(strB2)));
                        } else {
                            aVarA = a(aVar2, "strokeColor");
                            if (aVarA != null) {
                                wVarD2 = d(aVarA);
                            } else {
                                wVar2 = null;
                            }
                            strB3 = b(aVar2, "strokeAlpha");
                            if (strB3 != null) {
                                f3 = Float.parseFloat(strB3);
                            } else {
                                f3 = 1.0f;
                            }
                            strB4 = b(aVar2, "strokeWidth");
                            if (strB4 != null) {
                                f4 = Float.parseFloat(strB4);
                            } else {
                                f4 = 1.0f;
                            }
                            strB5 = b(aVar2, "strokeLineCap");
                            if (strB5 != null) {
                                iHashCode2 = strB5.hashCode();
                                if (iHashCode2 != -894674659) {
                                    if (iHashCode2 != 3035667) {
                                        if (iHashCode2 == 108704142 || !strB5.equals("round")) {
                                            kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                            return;
                                        } else {
                                            i4 = 1;
                                            i3 = i4;
                                        }
                                    } else if (strB5.equals("butt")) {
                                        kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                        return;
                                    } else {
                                        i4 = 0;
                                        i3 = i4;
                                    }
                                } else if (strB5.equals("square")) {
                                    kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                    return;
                                } else {
                                    i4 = 2;
                                    i3 = i4;
                                }
                            } else {
                                i3 = 0;
                            }
                            strB6 = b(aVar2, "strokeLineJoin");
                            if (strB6 != null) {
                                iHashCode = strB6.hashCode();
                                if (iHashCode != 93630586) {
                                    if (iHashCode != 103906565) {
                                        if (iHashCode == 108704142 || !strB6.equals("round")) {
                                            kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                            return;
                                        }
                                        i6 = 1;
                                    } else if (!strB6.equals("miter")) {
                                        kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                        return;
                                    }
                                } else {
                                    if (strB6.equals("bevel")) {
                                        kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                        return;
                                    }
                                    i6 = 2;
                                }
                            }
                            int i7 = i6;
                            strB7 = b(aVar2, "strokeMiterLimit");
                            if (strB7 != null) {
                                f5 = Float.parseFloat(strB7);
                            } else {
                                f5 = 1.0f;
                            }
                            strB8 = b(aVar2, "trimPathStart");
                            if (strB8 != null) {
                                f6 = Float.parseFloat(strB8);
                            } else {
                                f6 = 0.0f;
                            }
                            String strB21 = b(aVar2, "trimPathEnd");
                            float f14 = strB21 != null ? Float.parseFloat(strB21) : 1.0f;
                            strB9 = b(aVar2, "trimPathOffset");
                            if (strB9 != null) {
                                f7 = Float.parseFloat(strB9);
                            }
                            float f15 = f7;
                            if (eVar.f7307k) {
                                androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((d) l.g(1, eVar.f7305i)).f7285j.add(new n0(str2, listA, i2, wVar, f2, wVar2, f3, f4, i3, i7, f5, f6, f14, f15));
                        }
                        wVar2 = wVarD2;
                        strB3 = b(aVar2, "strokeAlpha");
                        if (strB3 != null) {
                            f3 = Float.parseFloat(strB3);
                        } else {
                            f3 = 1.0f;
                        }
                        strB4 = b(aVar2, "strokeWidth");
                        if (strB4 != null) {
                            f4 = Float.parseFloat(strB4);
                        } else {
                            f4 = 1.0f;
                        }
                        strB5 = b(aVar2, "strokeLineCap");
                        if (strB5 != null) {
                            iHashCode2 = strB5.hashCode();
                            if (iHashCode2 != -894674659) {
                                if (iHashCode2 != 3035667) {
                                    if (iHashCode2 == 108704142) {
                                    }
                                    kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                    return;
                                } else if (strB5.equals("butt")) {
                                    kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                    return;
                                } else {
                                    i4 = 0;
                                    i3 = i4;
                                }
                            } else if (strB5.equals("square")) {
                                kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                return;
                            } else {
                                i4 = 2;
                                i3 = i4;
                            }
                        } else {
                            i3 = 0;
                        }
                        strB6 = b(aVar2, "strokeLineJoin");
                        if (strB6 != null) {
                            iHashCode = strB6.hashCode();
                            if (iHashCode != 93630586) {
                                if (iHashCode != 103906565) {
                                    if (iHashCode == 108704142) {
                                    }
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                } else if (!strB6.equals("miter")) {
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                }
                            } else {
                                if (strB6.equals("bevel")) {
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                }
                                i6 = 2;
                            }
                        }
                        int i8 = i6;
                        strB7 = b(aVar2, "strokeMiterLimit");
                        if (strB7 != null) {
                            f5 = Float.parseFloat(strB7);
                        } else {
                            f5 = 1.0f;
                        }
                        strB8 = b(aVar2, "trimPathStart");
                        if (strB8 != null) {
                            f6 = Float.parseFloat(strB8);
                        } else {
                            f6 = 0.0f;
                        }
                        String strB22 = b(aVar2, "trimPathEnd");
                        float f16 = strB22 != null ? Float.parseFloat(strB22) : 1.0f;
                        strB9 = b(aVar2, "trimPathOffset");
                        if (strB9 != null) {
                            f7 = Float.parseFloat(strB9);
                        }
                        float f17 = f7;
                        if (eVar.f7307k) {
                            androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        ((d) l.g(1, eVar.f7305i)).f7285j.add(new n0(str2, listA, i2, wVar, f2, wVar2, f3, f4, i3, i8, f5, f6, f16, f17));
                    }
                    wVar = wVarD;
                    strB = b(aVar2, "fillAlpha");
                    if (strB != null) {
                        f2 = Float.parseFloat(strB);
                    } else {
                        f2 = 1.0f;
                    }
                    strB2 = b(aVar2, "strokeColor");
                    if (strB2 != null) {
                        wVarD2 = new b1(i0.b(a.d(strB2)));
                    } else {
                        aVarA = a(aVar2, "strokeColor");
                        if (aVarA != null) {
                            wVarD2 = d(aVarA);
                        } else {
                            wVar2 = null;
                        }
                        strB3 = b(aVar2, "strokeAlpha");
                        if (strB3 != null) {
                            f3 = Float.parseFloat(strB3);
                        } else {
                            f3 = 1.0f;
                        }
                        strB4 = b(aVar2, "strokeWidth");
                        if (strB4 != null) {
                            f4 = Float.parseFloat(strB4);
                        } else {
                            f4 = 1.0f;
                        }
                        strB5 = b(aVar2, "strokeLineCap");
                        if (strB5 != null) {
                            iHashCode2 = strB5.hashCode();
                            if (iHashCode2 != -894674659) {
                                if (iHashCode2 != 3035667) {
                                    if (iHashCode2 == 108704142) {
                                    }
                                    kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                    return;
                                } else if (strB5.equals("butt")) {
                                    kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                    return;
                                } else {
                                    i4 = 0;
                                    i3 = i4;
                                }
                            } else if (strB5.equals("square")) {
                                kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                return;
                            } else {
                                i4 = 2;
                                i3 = i4;
                            }
                        } else {
                            i3 = 0;
                        }
                        strB6 = b(aVar2, "strokeLineJoin");
                        if (strB6 != null) {
                            iHashCode = strB6.hashCode();
                            if (iHashCode != 93630586) {
                                if (iHashCode != 103906565) {
                                    if (iHashCode == 108704142) {
                                    }
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                } else if (!strB6.equals("miter")) {
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                }
                            } else {
                                if (strB6.equals("bevel")) {
                                    kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                    return;
                                }
                                i6 = 2;
                            }
                        }
                        int i9 = i6;
                        strB7 = b(aVar2, "strokeMiterLimit");
                        if (strB7 != null) {
                            f5 = Float.parseFloat(strB7);
                        } else {
                            f5 = 1.0f;
                        }
                        strB8 = b(aVar2, "trimPathStart");
                        if (strB8 != null) {
                            f6 = Float.parseFloat(strB8);
                        } else {
                            f6 = 0.0f;
                        }
                        String strB23 = b(aVar2, "trimPathEnd");
                        float f18 = strB23 != null ? Float.parseFloat(strB23) : 1.0f;
                        strB9 = b(aVar2, "trimPathOffset");
                        if (strB9 != null) {
                            f7 = Float.parseFloat(strB9);
                        }
                        float f19 = f7;
                        if (eVar.f7307k) {
                            androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        ((d) l.g(1, eVar.f7305i)).f7285j.add(new n0(str2, listA, i2, wVar, f2, wVar2, f3, f4, i3, i9, f5, f6, f18, f19));
                    }
                    wVar2 = wVarD2;
                    strB3 = b(aVar2, "strokeAlpha");
                    if (strB3 != null) {
                        f3 = Float.parseFloat(strB3);
                    } else {
                        f3 = 1.0f;
                    }
                    strB4 = b(aVar2, "strokeWidth");
                    if (strB4 != null) {
                        f4 = Float.parseFloat(strB4);
                    } else {
                        f4 = 1.0f;
                    }
                    strB5 = b(aVar2, "strokeLineCap");
                    if (strB5 != null) {
                        iHashCode2 = strB5.hashCode();
                        if (iHashCode2 != -894674659) {
                            if (iHashCode2 != 3035667) {
                                if (iHashCode2 == 108704142) {
                                }
                                kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                return;
                            } else if (strB5.equals("butt")) {
                                kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                                return;
                            } else {
                                i4 = 0;
                                i3 = i4;
                            }
                        } else if (strB5.equals("square")) {
                            kotlinx.io.a.y("unknown strokeCap: ".concat(strB5));
                            return;
                        } else {
                            i4 = 2;
                            i3 = i4;
                        }
                    } else {
                        i3 = 0;
                    }
                    strB6 = b(aVar2, "strokeLineJoin");
                    if (strB6 != null) {
                        iHashCode = strB6.hashCode();
                        if (iHashCode != 93630586) {
                            if (iHashCode != 103906565) {
                                if (iHashCode == 108704142) {
                                }
                                kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                return;
                            } else if (!strB6.equals("miter")) {
                                kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                return;
                            }
                        } else {
                            if (strB6.equals("bevel")) {
                                kotlinx.io.a.y("unknown strokeJoin: ".concat(strB6));
                                return;
                            }
                            i6 = 2;
                        }
                    }
                    int i10 = i6;
                    strB7 = b(aVar2, "strokeMiterLimit");
                    if (strB7 != null) {
                        f5 = Float.parseFloat(strB7);
                    } else {
                        f5 = 1.0f;
                    }
                    strB8 = b(aVar2, "trimPathStart");
                    if (strB8 != null) {
                        f6 = Float.parseFloat(strB8);
                    } else {
                        f6 = 0.0f;
                    }
                    String strB24 = b(aVar2, "trimPathEnd");
                    float f110 = strB24 != null ? Float.parseFloat(strB24) : 1.0f;
                    strB9 = b(aVar2, "trimPathOffset");
                    if (strB9 != null) {
                        f7 = Float.parseFloat(strB9);
                    }
                    float f111 = f7;
                    if (eVar.f7307k) {
                        androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                    }
                    ((d) l.g(1, eVar.f7305i)).f7285j.add(new n0(str2, listA, i2, wVar, f2, wVar2, f3, f4, i3, i10, f5, f6, f110, f111));
                } else {
                    continue;
                }
            } else if (nodeName.equals("clip-path")) {
                String strB25 = b(aVar2, "name");
                eVar.a(strB25 != null ? strB25 : "", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.vector.i0.a(b(aVar2, "pathData")));
                arrayList.add(BuildContext$Group.Virtual);
            }
        }
    }
}
