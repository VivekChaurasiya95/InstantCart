package app.rive.runtime.kotlin.fonts;

import android.util.Xml;
import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.e;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/SystemFontsParser;", "", "()V", "Companion", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SystemFontsParser {
    public static final int $stable = 0;

    @NotNull
    public static final String FALLBACK_FONTS_XML_PATH = "/system/etc/system_fallback.xml";

    @NotNull
    public static final String FONTS_XML_PATH = "/system/etc/fonts.xml";

    @NotNull
    public static final String SYSTEM_FONTS_XML_PATH = "/system/etc/system_fonts.xml";

    @NotNull
    private static final String TAG = "SystemFontsParser";

    @NotNull
    private static final List<Pair<Fonts.Weight, String>> fontFilesOrder;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<String> SYSTEM_FONTS_PATHS = a0.j("/system/fonts/", "/system/font/", "/data/fonts/", "/system/product/fonts/");

    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0002JD\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\r2\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002J&\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0004H\u0002J\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J!\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(2\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b)J\u0012\u0010*\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001a\u0010-\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J \u0010.\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001100H\u0002J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u00102\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J$\u00103\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0007\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J2\u00105\u001a\u0002062\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010082\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001100H\u0002J$\u00109\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001100H\u0002J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001c\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100(2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001a\u0010<\u001a\u0004\u0018\u00010\u00102\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0010H\u0002J\u0010\u0010?\u001a\u0002062\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lapp/rive/runtime/kotlin/fonts/SystemFontsParser$Companion;", "", "()V", "FALLBACK_FONTS_XML_PATH", "", "FONTS_XML_PATH", "SYSTEM_FONTS_PATHS", "", "getSYSTEM_FONTS_PATHS$kotlin_release", "()Ljava/util/List;", "SYSTEM_FONTS_XML_PATH", "TAG", "fontFilesOrder", "Lkotlin/Pair;", "Lapp/rive/runtime/kotlin/fonts/Fonts$Weight;", "fromFileFonts", "Lapp/rive/runtime/kotlin/fonts/Fonts$Family;", "Lapp/rive/runtime/kotlin/fonts/Fonts$Alias;", "filesList", "Lapp/rive/runtime/kotlin/fonts/Fonts$FileFont;", "aliasNames", "familyName", "familyLang", "familyVariant", "fromFontList", "fontList", "Lapp/rive/runtime/kotlin/fonts/Fonts$Font;", "lang", "variant", "getOptionalAttribute", "parser", "Lorg/xmlpull/v1/XmlPullParser;", "name", "default", "getRequiredAttribute", "parseFontsXML", "xmlFileStream", "Ljava/io/InputStream;", "parseFontsXML$kotlin_release", "parseFontsXMLMap", "", "parseFontsXMLMap$kotlin_release", "readAlias", "readAxis", "Lapp/rive/runtime/kotlin/fonts/Fonts$Axis;", "readFamily", "readFamilyEntry", "aliases", "", "readFileset", "readFont", "readLegacyFamily", "readNameset", "readNestedFamilies", "", "familiesMap", "", "readNestedFamiliesList", "readRootElement", "readRootElementMap", "remapAlias", "alias", "ogFamily", "skip", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pair<Fonts.Family, List<Fonts.Alias>> fromFileFonts(List<Fonts.FileFont> filesList, List<String> aliasNames, String familyName, String familyLang, String familyVariant) {
            String lang = familyLang;
            String variant = familyVariant;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = filesList.iterator();
            int i2 = 0;
            while (true) {
                String str = null;
                if (!it.hasNext()) {
                    if (linkedHashMap.isEmpty()) {
                        LogInstrumentation.e(SystemFontsParser.TAG, "Could not extract any valid fonts from <fileset> for legacy family '" + familyName + "'");
                        return new Pair<>(new Fonts.Family(familyName, variant, lang, p0.c()), EmptyList.f87280a);
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it2 = aliasNames.iterator();
                    while (it2.hasNext()) {
                        String string = StringsKt.u0((String) it2.next()).toString();
                        Fonts.Alias alias = string.length() > 0 ? new Fonts.Alias(string, familyName, null) : null;
                        if (alias != null) {
                            arrayList.add(alias);
                        }
                    }
                    if (variant == null) {
                        Fonts.FileFont fileFont = (Fonts.FileFont) CollectionsKt.firstOrNull(filesList);
                        variant = fileFont != null ? fileFont.getVariant() : null;
                    }
                    if (lang == null) {
                        Fonts.FileFont fileFont2 = (Fonts.FileFont) CollectionsKt.firstOrNull(filesList);
                        lang = fileFont2 != null ? fileFont2.getLang() : null;
                    }
                    String string2 = variant != null ? StringsKt.u0(variant).toString() : null;
                    if (string2 == null || StringsKt.T(string2)) {
                        string2 = null;
                    }
                    String string3 = lang != null ? StringsKt.u0(lang).toString() : null;
                    if (string3 != null && !StringsKt.T(string3)) {
                        str = string3;
                    }
                    return new Pair<>(new Fonts.Family(familyName, string2, str, linkedHashMap), arrayList);
                }
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                Fonts.FileFont fileFont3 = (Fonts.FileFont) next;
                if (i2 >= SystemFontsParser.fontFilesOrder.size()) {
                    int size = SystemFontsParser.fontFilesOrder.size();
                    String name = fileFont3.getName();
                    StringBuilder sbR = a.r(size, "Legacy family '", familyName, "' has more than ", " files in <fileset>. Ignoring extra file: '");
                    sbR.append(name);
                    sbR.append("'");
                    LogInstrumentation.w(SystemFontsParser.TAG, sbR.toString());
                } else {
                    Pair pair = (Pair) SystemFontsParser.fontFilesOrder.get(i2);
                    Fonts.Weight weight = (Fonts.Weight) pair.f87263a;
                    String str2 = (String) pair.b;
                    String string4 = StringsKt.u0(fileFont3.getName()).toString();
                    if (string4.length() == 0) {
                        androidx.compose.ui.unit.a.v("Skipping empty filename in <fileset> for family '", familyName, "'.", SystemFontsParser.TAG);
                    } else {
                        Fonts.Font font = new Fonts.Font(weight, str2, string4, null, 0, null, null, 112, null);
                        Object arrayList2 = linkedHashMap.get(weight);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap.put(weight, arrayList2);
                        }
                        ((List) arrayList2).add(font);
                    }
                }
                i2 = i3;
            }
        }

        private final Pair<Fonts.Family, List<Fonts.Alias>> fromFontList(String familyName, List<Fonts.Font> fontList, String lang, String variant) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Fonts.Font font : fontList) {
                if (StringsKt.T(font.getName())) {
                    androidx.compose.ui.unit.a.v("Skipping font with blank filename in family '", familyName, "'.", SystemFontsParser.TAG);
                } else {
                    Fonts.Weight weight = font.getWeight();
                    Object arrayList = linkedHashMap.get(weight);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(weight, arrayList);
                    }
                    ((List) arrayList).add(font);
                }
            }
            if (!linkedHashMap.isEmpty()) {
                return new Pair<>(new Fonts.Family(familyName, variant, lang, linkedHashMap), EmptyList.f87280a);
            }
            LogInstrumentation.w(SystemFontsParser.TAG, "Family '" + familyName + "' from <font> list resulted in no valid fonts. Creating empty family.");
            return new Pair<>(new Fonts.Family(familyName, variant, lang, p0.c()), EmptyList.f87280a);
        }

        private final String getOptionalAttribute(XmlPullParser parser, String name, String str) {
            String attributeValue = parser.getAttributeValue(null, name);
            return attributeValue == null ? str : attributeValue;
        }

        public static /* synthetic */ String getOptionalAttribute$default(Companion companion, XmlPullParser xmlPullParser, String str, String str2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            return companion.getOptionalAttribute(xmlPullParser, str, str2);
        }

        private final String getRequiredAttribute(XmlPullParser parser, String name) {
            String attributeValue = parser.getAttributeValue(null, name);
            if (attributeValue != null) {
                return attributeValue;
            }
            c.t(w.k("Missing required attribute: ", name));
            return null;
        }

        private final Fonts.Alias readAlias(XmlPullParser parser) throws XmlPullParserException, IOException {
            Companion companion;
            XmlPullParser xmlPullParser;
            parser.require(2, null, "alias");
            try {
                String requiredAttribute = getRequiredAttribute(parser, "name");
                String requiredAttribute2 = getRequiredAttribute(parser, "to");
                companion = this;
                xmlPullParser = parser;
                try {
                    String optionalAttribute$default = getOptionalAttribute$default(companion, xmlPullParser, "weight", null, 4, null);
                    Fonts.Weight weightFromString = optionalAttribute$default != null ? Fonts.Weight.INSTANCE.fromString(optionalAttribute$default) : null;
                    companion.skip(xmlPullParser);
                    if (!StringsKt.T(requiredAttribute) && !StringsKt.T(requiredAttribute2)) {
                        return new Fonts.Alias(StringsKt.u0(requiredAttribute).toString(), StringsKt.u0(requiredAttribute2).toString(), weightFromString);
                    }
                    LogInstrumentation.w(SystemFontsParser.TAG, "Skipping alias with blank name ('" + requiredAttribute + "') or to ('" + requiredAttribute2 + "').");
                    return null;
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    LogInstrumentation.e(SystemFontsParser.TAG, "Skipping alias due to missing required attribute: " + e.getMessage());
                    companion.skip(xmlPullParser);
                    return null;
                }
            } catch (IllegalArgumentException e3) {
                e = e3;
                companion = this;
                xmlPullParser = parser;
            }
        }

        private final Fonts.Axis readAxis(XmlPullParser parser) throws XmlPullParserException, IOException {
            String requiredAttribute = getRequiredAttribute(parser, "tag");
            String requiredAttribute2 = getRequiredAttribute(parser, "stylevalue");
            skip(parser);
            if (!StringsKt.T(requiredAttribute) && !StringsKt.T(requiredAttribute2)) {
                return new Fonts.Axis(requiredAttribute, requiredAttribute2);
            }
            c.t("Axis tag found with blank 'tag' or 'stylevalue'.");
            return null;
        }

        private final Fonts.Family readFamily(String familyName, XmlPullParser parser) throws XmlPullParserException, IOException {
            Companion companion = SystemFontsParser.INSTANCE;
            String optionalAttribute$default = getOptionalAttribute$default(companion, parser, "lang", null, 4, null);
            String optionalAttribute$default2 = getOptionalAttribute$default(companion, parser, "variant", null, 4, null);
            String optionalAttribute$default3 = getOptionalAttribute$default(companion, parser, "ignore", null, 4, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    name.getClass();
                    if (Intrinsics.e(StringsKt.u0(name).toString(), "font")) {
                        try {
                            Fonts.Font font = readFont(parser);
                            Fonts.Weight weight = font.getWeight();
                            Object arrayList = linkedHashMap.get(weight);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(weight, arrayList);
                            }
                            ((List) arrayList).add(font);
                        } catch (Exception e2) {
                            LogInstrumentation.e(SystemFontsParser.TAG, w.n("Failed to read <font> in family '", familyName, "': ", e2.getMessage()), e2);
                        }
                    } else {
                        skip(parser);
                    }
                }
            }
            if (CollectionsKt.N(a0.j("true", "1"), optionalAttribute$default3) || linkedHashMap.isEmpty()) {
                return null;
            }
            return new Fonts.Family(familyName, optionalAttribute$default2, optionalAttribute$default, linkedHashMap);
        }

        private final Fonts.Family readFamilyEntry(XmlPullParser parser, List<Fonts.Alias> aliases) throws XmlPullParserException, IOException {
            parser.require(2, null, "family");
            String optionalAttribute$default = getOptionalAttribute$default(this, parser, "name", null, 4, null);
            String string = optionalAttribute$default != null ? StringsKt.u0(optionalAttribute$default).toString() : null;
            if (string != null && string.length() > 0) {
                return readFamily(string, parser);
            }
            Pair<Fonts.Family, List<Fonts.Alias>> legacyFamily = readLegacyFamily(parser);
            if (legacyFamily == null) {
                return null;
            }
            Fonts.Family family = (Fonts.Family) legacyFamily.f87263a;
            List list = (List) legacyFamily.b;
            if (!list.isEmpty()) {
                LogInstrumentation.w(SystemFontsParser.TAG, "Legacy family generated aliases - these will be processed globally.");
                aliases.addAll(list);
            }
            return family;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009d  */
        /* JADX WARN: Instruction removed from duplicated block: B:33:0x009d, please report this as an issue */
        private final List<Fonts.FileFont> readFileset(XmlPullParser parser) throws XmlPullParserException, IOException {
            XmlPullParser xmlPullParser;
            String string;
            ListBuilder listBuilderB = z.b();
            parser.require(2, null, "fileset");
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    name.getClass();
                    if (Intrinsics.e(StringsKt.u0(name).toString(), "file")) {
                        Companion companion = SystemFontsParser.INSTANCE;
                        xmlPullParser = parser;
                        String optionalAttribute$default = getOptionalAttribute$default(companion, xmlPullParser, "variant", null, 4, null);
                        if (optionalAttribute$default == null || StringsKt.T(optionalAttribute$default)) {
                            optionalAttribute$default = null;
                        }
                        String optionalAttribute$default2 = getOptionalAttribute$default(companion, xmlPullParser, "lang", null, 4, null);
                        if (optionalAttribute$default2 == null || StringsKt.T(optionalAttribute$default2)) {
                            optionalAttribute$default2 = null;
                        }
                        StringBuilder sb = new StringBuilder();
                        if (xmlPullParser.next() == 4) {
                            String text = xmlPullParser.getText();
                            if (text == null || (string = StringsKt.u0(text).toString()) == null) {
                                string = "";
                            }
                            sb.append(string);
                            xmlPullParser.next();
                        }
                        String string2 = sb.toString();
                        if (xmlPullParser.getEventType() == 3) {
                            String name2 = xmlPullParser.getName();
                            name2.getClass();
                            if (!Intrinsics.e(StringsKt.u0(name2).toString(), "file")) {
                                LogInstrumentation.w(SystemFontsParser.TAG, "Expected </file> tag after reading text, found " + xmlPullParser.getEventType() + " " + xmlPullParser.getName());
                            }
                        } else {
                            LogInstrumentation.w(SystemFontsParser.TAG, "Expected </file> tag after reading text, found " + xmlPullParser.getEventType() + " " + xmlPullParser.getName());
                        }
                        if (string2.length() == 0) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            listBuilderB.add(new Fonts.FileFont(string2, optionalAttribute$default, optionalAttribute$default2));
                        } else {
                            LogInstrumentation.w(SystemFontsParser.TAG, "Skipping <file> tag with empty content within <fileset>");
                        }
                    } else {
                        xmlPullParser = parser;
                        SystemFontsParser.INSTANCE.skip(xmlPullParser);
                    }
                    parser = xmlPullParser;
                }
            }
            return z.a(listBuilderB);
        }

        private final Fonts.Font readFont(XmlPullParser parser) throws XmlPullParserException, IOException {
            String text;
            Integer intOrNull;
            parser.require(2, null, "font");
            Fonts.Weight.Companion companion = Fonts.Weight.INSTANCE;
            Fonts.Weight weightFromString = companion.fromString(getOptionalAttribute(parser, "weight", String.valueOf(companion.getNORMAL().getWeight())));
            String optionalAttribute = getOptionalAttribute(parser, ComposeSessionReplayConstants.CSS.STYLE, "normal");
            String str = optionalAttribute == null ? "normal" : optionalAttribute;
            String optionalAttribute$default = getOptionalAttribute$default(this, parser, FirebaseAnalytics.Param.INDEX, null, 4, null);
            int iIntValue = (optionalAttribute$default == null || (intOrNull = StringsKt.toIntOrNull(optionalAttribute$default)) == null) ? 0 : intOrNull.intValue();
            String optionalAttribute$default2 = getOptionalAttribute$default(this, parser, "postScriptName", null, 4, null);
            if (optionalAttribute$default2 == null || StringsKt.T(optionalAttribute$default2)) {
                optionalAttribute$default2 = null;
            }
            String optionalAttribute$default3 = getOptionalAttribute$default(this, parser, "fallbackFor", null, 4, null);
            String str2 = (optionalAttribute$default3 == null || StringsKt.T(optionalAttribute$default3)) ? null : optionalAttribute$default3;
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            while (parser.next() != 3) {
                int eventType = parser.getEventType();
                if (eventType == 2) {
                    String name = parser.getName();
                    name.getClass();
                    if (Intrinsics.e(StringsKt.u0(name).toString(), "axis")) {
                        try {
                            arrayList.add(readAxis(parser));
                        } catch (Exception e2) {
                            LogInstrumentation.e(SystemFontsParser.TAG, "Failed to read <axis> tag: " + e2.getMessage(), e2);
                        }
                    } else {
                        skip(parser);
                    }
                } else if (eventType == 4 && (text = parser.getText()) != null) {
                    sb.append(text);
                }
            }
            String string = StringsKt.u0(sb.toString()).toString();
            String str3 = string.length() == 0 ? null : string;
            if (str3 != null) {
                return new Fonts.Font(weightFromString, str, str3, !arrayList.isEmpty() ? arrayList : null, iIntValue, optionalAttribute$default2, str2);
            }
            e.f("Font tag found with empty filename");
            return null;
        }

        private final Pair<Fonts.Family, List<Fonts.Alias>> readLegacyFamily(XmlPullParser parser) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String optionalAttribute$default = getOptionalAttribute$default(this, parser, "variant", null, 4, null);
            String optionalAttribute$default2 = getOptionalAttribute$default(this, parser, "lang", null, 4, null);
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    try {
                        String name = parser.getName();
                        name.getClass();
                        String string = StringsKt.u0(name).toString();
                        int iHashCode = string.hashCode();
                        if (iHashCode != -854981274) {
                            if (iHashCode != 3148879) {
                                if (iHashCode == 1721971191 && string.equals("nameset")) {
                                    arrayList.addAll(readNameset(parser));
                                } else {
                                    skip(parser);
                                }
                            } else if (string.equals("font")) {
                                arrayList3.add(readFont(parser));
                            } else {
                                skip(parser);
                            }
                        } else if (string.equals("fileset")) {
                            arrayList2.addAll(readFileset(parser));
                        } else {
                            skip(parser);
                        }
                    } catch (Exception e2) {
                        LogInstrumentation.e(SystemFontsParser.TAG, w.n("Error reading tag '", parser.getName(), "' inside legacy family - Skipping tag - ", e2.getMessage()), e2);
                    }
                }
            }
            if (!arrayList3.isEmpty()) {
                return fromFontList(arrayList.isEmpty() ? "" : arrayList.remove(0), arrayList3, optionalAttribute$default2, optionalAttribute$default);
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            if (arrayList.isEmpty()) {
                arrayList.add("");
            }
            return fromFileFonts(arrayList2, arrayList, StringsKt.u0(arrayList.remove(0)).toString(), optionalAttribute$default2, optionalAttribute$default);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x0069, please report this as an issue */
        private final List<String> readNameset(XmlPullParser parser) throws XmlPullParserException, IOException {
            String string;
            parser.require(2, null, "nameset");
            ArrayList arrayList = new ArrayList();
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    name.getClass();
                    if (Intrinsics.e(StringsKt.u0(name).toString(), "name")) {
                        String str = "";
                        if (parser.next() == 4) {
                            String text = parser.getText();
                            if (text != null && (string = StringsKt.u0(text).toString()) != null) {
                                str = string;
                            }
                            parser.next();
                        }
                        if (parser.getEventType() == 3) {
                            String name2 = parser.getName();
                            name2.getClass();
                            if (!Intrinsics.e(StringsKt.u0(name2).toString(), "name")) {
                                LogInstrumentation.w(SystemFontsParser.TAG, "Expected </name> tag after reading text, but found " + parser.getEventType() + " " + parser.getName());
                            }
                        } else {
                            LogInstrumentation.w(SystemFontsParser.TAG, "Expected </name> tag after reading text, but found " + parser.getEventType() + " " + parser.getName());
                        }
                        if (!StringsKt.T(str)) {
                            arrayList.add(str);
                        }
                    } else {
                        skip(parser);
                    }
                }
            }
            return arrayList;
        }

        private final void readNestedFamilies(XmlPullParser parser, Map<String, Fonts.Family> familiesMap, List<Fonts.Alias> aliases) throws XmlPullParserException, IOException {
            parser.require(2, null, "familyset");
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    name.getClass();
                    String string = StringsKt.u0(name).toString();
                    if (Intrinsics.e(string, "family")) {
                        Fonts.Family familyEntry = readFamilyEntry(parser, aliases);
                        if (familyEntry != null) {
                            String name2 = familyEntry.getName();
                            familiesMap.put((name2 == null || name2.length() == 0) ? ((Fonts.Font) CollectionsKt.U(b0.r(familyEntry.getFonts().values()))).getName() : familyEntry.getName(), familyEntry);
                        }
                    } else if (Intrinsics.e(string, "alias")) {
                        Fonts.Alias alias = readAlias(parser);
                        if (alias != null) {
                            aliases.add(alias);
                        }
                    } else {
                        skip(parser);
                    }
                }
            }
        }

        private final List<Fonts.Family> readNestedFamiliesList(XmlPullParser parser, List<Fonts.Alias> aliases) throws XmlPullParserException, IOException {
            parser.require(2, null, "familyset");
            ArrayList arrayList = new ArrayList();
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    name.getClass();
                    String string = StringsKt.u0(name).toString();
                    if (Intrinsics.e(string, "family")) {
                        Fonts.Family familyEntry = readFamilyEntry(parser, aliases);
                        if (familyEntry != null) {
                            arrayList.add(familyEntry);
                        }
                    } else if (Intrinsics.e(string, "alias")) {
                        Fonts.Alias alias = readAlias(parser);
                        if (alias != null) {
                            aliases.add(alias);
                        }
                    } else {
                        skip(parser);
                    }
                }
            }
            return arrayList;
        }

        private final List<Fonts.Family> readRootElement(XmlPullParser parser) throws XmlPullParserException, IOException {
            boolean z;
            Object next;
            Fonts.Family familyRemapAlias;
            Object next2;
            parser.require(2, null, null);
            String name = parser.getName();
            if (!Intrinsics.e(name, "familyset") && !Intrinsics.e(name, "fonts-modification") && !Intrinsics.e(name, PaymentConstants.Category.CONFIG)) {
                androidx.compose.ui.unit.a.v("Unexpected root tag '", name, "' in font XML", SystemFontsParser.TAG);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<Fonts.Alias> arrayList2 = new ArrayList();
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name2 = parser.getName();
                    name2.getClass();
                    String string = StringsKt.u0(name2).toString();
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1359677826) {
                        if (iHashCode != -1281860764) {
                            if (iHashCode == 92902992 && string.equals("alias")) {
                                Fonts.Alias alias = readAlias(parser);
                                if (alias != null) {
                                    arrayList2.add(alias);
                                }
                            } else {
                                skip(parser);
                            }
                        } else if (string.equals("family")) {
                            Fonts.Family familyEntry = readFamilyEntry(parser, arrayList2);
                            if (familyEntry != null) {
                                arrayList.add(familyEntry);
                            }
                        } else {
                            skip(parser);
                        }
                    } else if (string.equals("familyset")) {
                        arrayList.addAll(readNestedFamiliesList(parser, arrayList2));
                    } else {
                        skip(parser);
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Fonts.Family) it.next()).getName());
            }
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(arrayList3);
            for (Fonts.Alias alias2 : arrayList2) {
                if (!linkedHashSetH0.contains(alias2.getName())) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.e(((Fonts.Family) next2).getName(), alias2.getOriginal()));
                    Fonts.Family family = (Fonts.Family) next2;
                    if (family != null) {
                        Fonts.Family familyRemapAlias2 = SystemFontsParser.INSTANCE.remapAlias(alias2, family);
                        if (familyRemapAlias2 != null) {
                            linkedHashSetH0.add(alias2.getName());
                            arrayList.add(familyRemapAlias2);
                        } else {
                            LogInstrumentation.w(SystemFontsParser.TAG, l.q("Could not remap alias '", alias2.getName(), "' because target '", alias2.getOriginal(), "' not found."));
                        }
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList2);
            for (boolean z2 = true; z2 && !arrayList4.isEmpty(); z2 = z) {
                Iterator it3 = arrayList4.iterator();
                z = false;
                while (it3.hasNext()) {
                    Fonts.Alias alias3 = (Fonts.Alias) it3.next();
                    if (linkedHashSetH0.contains(alias3.getName())) {
                        it3.remove();
                    } else {
                        Iterator it4 = arrayList.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                        } while (!Intrinsics.e(((Fonts.Family) next).getName(), alias3.getOriginal()));
                        Fonts.Family family2 = (Fonts.Family) next;
                        if (family2 != null && (familyRemapAlias = SystemFontsParser.INSTANCE.remapAlias(alias3, family2)) != null) {
                            linkedHashSetH0.add(alias3.getName());
                            arrayList.add(familyRemapAlias);
                            it3.remove();
                            z = true;
                        }
                    }
                }
            }
            return arrayList;
        }

        private final Map<String, Fonts.Family> readRootElementMap(XmlPullParser parser) throws XmlPullParserException, IOException {
            boolean z;
            Fonts.Family familyRemapAlias;
            parser.require(2, null, null);
            String name = parser.getName();
            if (!Intrinsics.e(name, "familyset") && !Intrinsics.e(name, "fonts-modification") && !Intrinsics.e(name, PaymentConstants.Category.CONFIG)) {
                androidx.compose.ui.unit.a.v("Unexpected root tag '", name, "' in font XML", SystemFontsParser.TAG);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList<Fonts.Alias> arrayList = new ArrayList();
            while (parser.next() != 3) {
                if (parser.getEventType() == 2) {
                    String name2 = parser.getName();
                    name2.getClass();
                    String string = StringsKt.u0(name2).toString();
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1359677826) {
                        if (iHashCode != -1281860764) {
                            if (iHashCode == 92902992 && string.equals("alias")) {
                                Fonts.Alias alias = readAlias(parser);
                                if (alias != null) {
                                    arrayList.add(alias);
                                }
                            } else {
                                skip(parser);
                            }
                        } else if (string.equals("family")) {
                            Fonts.Family familyEntry = readFamilyEntry(parser, arrayList);
                            if (familyEntry != null) {
                                String name3 = familyEntry.getName();
                                linkedHashMap.put((name3 == null || name3.length() == 0) ? ((Fonts.Font) CollectionsKt.U(b0.r(familyEntry.getFonts().values()))).getName() : familyEntry.getName(), familyEntry);
                            }
                        } else {
                            skip(parser);
                        }
                    } else if (string.equals("familyset")) {
                        readNestedFamilies(parser, linkedHashMap, arrayList);
                    } else {
                        skip(parser);
                    }
                }
            }
            for (Fonts.Alias alias2 : arrayList) {
                if (linkedHashMap.containsKey(alias2.getName())) {
                    androidx.compose.ui.unit.a.v("Skipping alias '", alias2.getName(), "' because a family with that name already exists.", SystemFontsParser.TAG);
                } else {
                    Fonts.Family family = (Fonts.Family) linkedHashMap.get(alias2.getOriginal());
                    if (family != null) {
                        Fonts.Family familyRemapAlias2 = SystemFontsParser.INSTANCE.remapAlias(alias2, family);
                        if (familyRemapAlias2 != null) {
                            linkedHashMap.put(alias2.getName(), familyRemapAlias2);
                        } else {
                            LogInstrumentation.w(SystemFontsParser.TAG, l.q("Could not remap alias '", alias2.getName(), "' because target '", alias2.getOriginal(), "' not found."));
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (boolean z2 = true; z2 && !arrayList2.isEmpty(); z2 = z) {
                Iterator it = arrayList2.iterator();
                z = false;
                while (it.hasNext()) {
                    Fonts.Alias alias3 = (Fonts.Alias) it.next();
                    if (linkedHashMap.containsKey(alias3.getName())) {
                        it.remove();
                    } else {
                        Fonts.Family family2 = (Fonts.Family) linkedHashMap.get(alias3.getOriginal());
                        if (family2 != null && (familyRemapAlias = SystemFontsParser.INSTANCE.remapAlias(alias3, family2)) != null) {
                            linkedHashMap.put(alias3.getName(), familyRemapAlias);
                            it.remove();
                            z = true;
                        }
                    }
                }
            }
            return linkedHashMap;
        }

        private final Fonts.Family remapAlias(Fonts.Alias alias, Fonts.Family ogFamily) {
            Fonts.Weight weight = alias.getWeight();
            if (weight == null) {
                return new Fonts.Family(alias.getName(), ogFamily.getVariant(), ogFamily.getLang(), ogFamily.getFonts());
            }
            List<Fonts.Font> list = ogFamily.getFonts().get(weight);
            if (list != null && !list.isEmpty()) {
                return new Fonts.Family(alias.getName(), ogFamily.getVariant(), ogFamily.getLang(), o0.b(new Pair(weight, list)));
            }
            String name = alias.getName();
            int weight2 = weight.getWeight();
            String original = alias.getOriginal();
            StringBuilder sbR = a.r(weight2, "Alias '", name, "' targets weight ", " in family '");
            sbR.append(original);
            sbR.append("', but that doesn't exist");
            LogInstrumentation.w(SystemFontsParser.TAG, sbR.toString());
            return null;
        }

        private final void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
            int i2 = 1;
            while (i2 > 0) {
                int next = parser.next();
                if (next == 1) {
                    return;
                }
                if (next == 2) {
                    i2++;
                } else if (next == 3) {
                    i2--;
                }
            }
        }

        @NotNull
        public final List<String> getSYSTEM_FONTS_PATHS$kotlin_release() {
            return SystemFontsParser.SYSTEM_FONTS_PATHS;
        }

        @NotNull
        public final List<Fonts.Family> parseFontsXML$kotlin_release(@NotNull InputStream xmlFileStream) throws XmlPullParserException, IOException {
            xmlFileStream.getClass();
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(xmlFileStream, null);
            xmlPullParserNewPullParser.nextTag();
            return readRootElement(xmlPullParserNewPullParser);
        }

        @NotNull
        public final Map<String, Fonts.Family> parseFontsXMLMap$kotlin_release(@NotNull InputStream xmlFileStream) throws XmlPullParserException, IOException {
            xmlFileStream.getClass();
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(xmlFileStream, null);
            xmlPullParserNewPullParser.nextTag();
            return readRootElementMap(xmlPullParserNewPullParser);
        }

        private Companion() {
        }
    }

    static {
        Fonts.Weight.Companion companion = Fonts.Weight.INSTANCE;
        fontFilesOrder = a0.j(new Pair(companion.getNORMAL(), "normal"), new Pair(companion.getBOLD(), "normal"), new Pair(companion.getNORMAL(), "italic"), new Pair(companion.getBOLD(), "italic"));
    }
}
