package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f9473a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9474c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f9475d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f9476e = new SparseArray();

    public j(Context context, ConstraintLayout constraintLayout, int i2) {
        String str;
        this.f9473a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            h hVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                a(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                h hVar2 = new h(context, xml);
                                this.f9475d.put(hVar2.f9465a, hVar2);
                                hVar = hVar2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                i iVar = new i(context, xml);
                                if (hVar != null) {
                                    hVar.b.add(iVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i2, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i2, e3);
        }
    }

    public final void a(Context context, XmlResourceParser xmlResourceParser) {
        q qVar = new q();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains(RemoteSettings.FORWARD_SLASH_STRING) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                qVar.q(context, xmlResourceParser);
                this.f9476e.put(identifier, qVar);
                return;
            }
        }
    }

    public final void b(float f2, float f3, int i2) {
        int i3 = this.b;
        int i4 = 0;
        ConstraintLayout constraintLayout = this.f9473a;
        SparseArray sparseArray = this.f9475d;
        if (i3 == i2) {
            h hVar = i2 == -1 ? (h) sparseArray.valueAt(0) : (h) sparseArray.get(i3);
            int i5 = this.f9474c;
            if (i5 == -1 || !((i) hVar.b.get(i5)).a(f2, f3)) {
                ArrayList arrayList = hVar.b;
                while (true) {
                    if (i4 >= arrayList.size()) {
                        i4 = -1;
                        break;
                    } else if (((i) arrayList.get(i4)).a(f2, f3)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                ArrayList arrayList2 = hVar.b;
                if (this.f9474c == i4) {
                    return;
                }
                q qVar = i4 == -1 ? null : ((i) arrayList2.get(i4)).f9472f;
                if (i4 != -1) {
                    int i6 = ((i) arrayList2.get(i4)).f9471e;
                }
                if (qVar == null) {
                    return;
                }
                this.f9474c = i4;
                qVar.b(constraintLayout);
                return;
            }
            return;
        }
        this.b = i2;
        h hVar2 = (h) sparseArray.get(i2);
        ArrayList arrayList3 = hVar2.b;
        while (true) {
            if (i4 >= arrayList3.size()) {
                i4 = -1;
                break;
            } else if (((i) arrayList3.get(i4)).a(f2, f3)) {
                break;
            } else {
                i4++;
            }
        }
        ArrayList arrayList4 = hVar2.b;
        q qVar2 = i4 == -1 ? hVar2.f9467d : ((i) arrayList4.get(i4)).f9472f;
        if (i4 != -1) {
            int i7 = ((i) arrayList4.get(i4)).f9471e;
        }
        if (qVar2 != null) {
            this.f9474c = i4;
            qVar2.b(constraintLayout);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i2 + ", dim =" + f2 + ", " + f3);
    }
}
