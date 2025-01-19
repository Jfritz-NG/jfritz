package de.moonflower.jfritz.box.fritzbox.callerlist;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.message.BasicNameValuePair;

import de.moonflower.jfritz.box.BoxCallBackListener;
import de.moonflower.jfritz.box.fritzbox.FritzBox;
import de.moonflower.jfritz.struct.Call;
import de.moonflower.jfritz.struct.IProgressListener;
import org.jfritz.fboxlib.exceptions.InvalidCredentialsException;
import org.jfritz.fboxlib.exceptions.LoginBlockedException;
import org.jfritz.fboxlib.exceptions.PageNotFoundException;

public class FritzBoxCallList_Actual extends FritzBoxCallList_Pre_07_20 {

	public FritzBoxCallList_Actual(FritzBox fritzBox, Vector<BoxCallBackListener> callbackListener) {
		super(fritzBox, callbackListener);
	}

	@Override
	public void clearCallerList() throws ClientProtocolException, IOException, LoginBlockedException, InvalidCredentialsException, PageNotFoundException {
		List<NameValuePair> postdata = new ArrayList<NameValuePair>();
				
		postdata.add(new BasicNameValuePair("clear",""));
		postdata.add(new BasicNameValuePair("callstab","all"));
		
		fritzBox.postToPageAndGetAsString(getFonCallsListLuaUrl(), postdata);
	}
}
