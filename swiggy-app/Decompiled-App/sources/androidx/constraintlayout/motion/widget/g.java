package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final HashMap b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f9330a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        try {
            map.put("KeyAttribute", d.class.getConstructor(null));
            map.put("KeyPosition", i.class.getConstructor(null));
            map.put("KeyCycle", f.class.getConstructor(null));
            map.put("KeyTimeCycle", k.class.getConstructor(null));
            map.put("KeyTrigger", m.class.getConstructor(null));
        } catch (NoSuchMethodException e2) {
            Log.e("KeyFrames", "unable to load", e2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public g(Context context, XmlResourceParser xmlResourceParser) {
        HashMap map;
        HashMap map2;
        b kVar;
        try {
            int eventType = xmlResourceParser.getEventType();
            b bVar = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    if (b.containsKey(name)) {
                        switch (name.hashCode()) {
                            case -300573030:
                                if (!name.equals("KeyTimeCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                kVar = new k();
                                kVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kVar);
                                bVar = kVar;
                                break;
                                break;
                            case -298435811:
                                if (!name.equals("KeyAttribute")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                kVar = new d();
                                kVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kVar);
                                bVar = kVar;
                                break;
                                break;
                            case 540053991:
                                if (!name.equals("KeyCycle")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                kVar = new f();
                                kVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kVar);
                                bVar = kVar;
                                break;
                                break;
                            case 1153397896:
                                if (!name.equals("KeyPosition")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                kVar = new i();
                                kVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kVar);
                                bVar = kVar;
                                break;
                                break;
                            case 1308496505:
                                if (!name.equals("KeyTrigger")) {
                                    throw new NullPointerException("Key " + name + " not found");
                                }
                                kVar = new m();
                                kVar.e(context, Xml.asAttributeSet(xmlResourceParser));
                                b(kVar);
                                bVar = kVar;
                                break;
                                break;
                            default:
                                throw new NullPointerException("Key " + name + " not found");
                        }
                    }
                    if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (bVar != null && (map2 = bVar.f9260d) != null) {
                            androidx.constraintlayout.widget.a.d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && bVar != null && (map = bVar.f9260d) != null) {
                        androidx.constraintlayout.widget.a.d(context, xmlResourceParser, map);
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e2) {
            Log.e("KeyFrames", "Error parsing XML resource", e2);
        } catch (XmlPullParserException e3) {
            Log.e("KeyFrames", "Error parsing XML resource", e3);
        }
    }

    public final void a(p pVar) {
        ArrayList arrayList = pVar.w;
        HashMap map = this.f9330a;
        ArrayList arrayList2 = (ArrayList) map.get(Integer.valueOf(pVar.f9375c));
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        ArrayList<b> arrayList3 = (ArrayList) map.get(-1);
        if (arrayList3 != null) {
            for (b bVar : arrayList3) {
                String str = ((androidx.constraintlayout.widget.e) pVar.b.getLayoutParams()).Y;
                String str2 = bVar.f9259c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    arrayList.add(bVar);
                }
            }
        }
    }

    public final void b(b bVar) {
        HashMap map = this.f9330a;
        if (!map.containsKey(Integer.valueOf(bVar.b))) {
            map.put(Integer.valueOf(bVar.b), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(bVar.b));
        if (arrayList != null) {
            arrayList.add(bVar);
        }
    }
}
