package com.newrelic.agent.android.sessionReplay.models;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RRWebElementNode implements RRWebNode {
    public static String TAG_TYPE_BODY = "body";
    public static String TAG_TYPE_DIV = "div";
    public static String TAG_TYPE_HEAD = "head";
    public static String TAG_TYPE_HTML = "html";
    public static String TAG_TYPE_INPUT = "input";
    public static String TAG_TYPE_LABEL = "label";
    public static String TAG_TYPE_PROGRESS = "progress";
    public static String TAG_TYPE_STYLE = "style";
    public static String TAG_TYPE_VALUE = "value";
    public Attributes attributes;
    public List<RRWebNode> childNodes;
    public int id;
    public String tagName;
    public int type = 2;

    public RRWebElementNode(Attributes attributes, String str, int i2, ArrayList<RRWebNode> arrayList) {
        this.attributes = attributes;
        this.tagName = str;
        this.id = i2;
        this.childNodes = arrayList;
    }
}
