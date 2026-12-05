package in.org.npci.commonlibrary;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes5.dex */
public class h extends DefaultHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<g> f27794a;
    private List<j> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f27795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f27796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f27797e;

    public h(String str) throws c {
        this.f27794a = new ArrayList();
        this.b = new ArrayList();
        this.f27795c = null;
        this.f27796d = null;
        this.f27797e = null;
        this.f27794a = new ArrayList();
        this.b = new ArrayList();
        try {
            SAXParserFactory.newInstance().newSAXParser().parse(new InputSource(new StringReader(str)), this);
        } catch (IOException | ParserConfigurationException | SAXException unused) {
            throw new c(d.PARSER_MISCONFIG);
        }
    }

    public List<g> a() {
        return this.f27794a;
    }

    public List<j> b() {
        return this.b;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i2, int i3) {
        this.f27797e += String.copyValueOf(cArr, i2, i3).trim();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        List list;
        Object obj;
        str3.getClass();
        switch (str3) {
            case "key":
                list = this.f27794a;
                obj = this.f27795c;
                list.add(obj);
                break;
            case "param":
                list = this.b;
                obj = this.f27796d;
                list.add(obj);
                break;
            case "paramValue":
                this.f27796d.b(this.f27797e);
                break;
            case "keyValue":
                this.f27795c.c(this.f27797e);
                break;
        }
        this.f27797e = "";
    }

    public void finalize() {
        System.out.println("KeyParser Destroyed");
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        str3.getClass();
        if (str3.equals(PayU3DS2Constants.KEY)) {
            g gVar = new g();
            this.f27795c = gVar;
            gVar.a(attributes.getValue(CLConstants.FIELD_KI));
            this.f27795c.b(attributes.getValue("code"));
        } else if (str3.equals("param")) {
            j jVar = new j();
            this.f27796d = jVar;
            jVar.a(attributes.getValue("code"));
            this.f27796d.c(attributes.getValue("owner"));
        }
        this.f27797e = "";
    }

    public h() {
        this.f27794a = new ArrayList();
        this.b = new ArrayList();
        this.f27795c = null;
        this.f27796d = null;
        this.f27797e = null;
    }
}
