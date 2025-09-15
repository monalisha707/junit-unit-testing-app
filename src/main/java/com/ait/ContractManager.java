package com.ait;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ContractManager {
	
	
	Map<String, Contract> map=new ConcurrentHashMap<>();
	
	public void addContract(String fname,String lname,String contractNo) {
		Contract cont= new Contract(fname, lname, contractNo);
		
		//validate Contract
		validateContract(cont);
		
		checkContractAllreadyExist(cont);
		
		map.put(generateKey(cont), cont);
		
		
	}
	
	public 	Collection<Contract> getAllContract(){
		return map.values();
	}
	
	//test contract validity
	private void validateContract(Contract contract) {
		contract.validateFname();
		contract.validateLname();
		contract.validateContractNo();
		
	}
	
	private void checkContractAllreadyExist(Contract cont) {
		if(map.containsKey(generateKey(cont))) {
			throw new RuntimeException("Contract already exist");
		}
		
	}
	
	private String generateKey(Contract cont) {
		return String.format("%s-%s", cont.getFname(),cont.getLname());
	}

}
