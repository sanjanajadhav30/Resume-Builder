 import { Injectable } from '@angular/core';
import serverurl from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Register } from '../models/register';
@Injectable({
  providedIn: 'root'
})
export class RegisterService {

  constructor(private http:HttpClient) { }

  getalluser():Observable<RegisterService[]>
  {
    return this.http.get<RegisterService[]>(serverurl+"/register")
  }
  addem(ad:RegisterService):Observable<RegisterService>
  {
    return this.http.post<RegisterService>(serverurl+"/register",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/register/"+id)
  }
  update(id:any,ad:RegisterService):Observable<RegisterService>
  {
    return this.http.put<RegisterService>(serverurl+"/register/"+id,ad)
  }
  search(id:any):Observable<RegisterService>
  {
    return this.http.get<RegisterService>(serverurl+"/register/"+id)
  }
  login(em:any,ps:any):Observable<RegisterService[]>
  {
    return this.http.get<RegisterService[]>(serverurl+"/register/"+em+"/"+ps)
  }
  searchbyemail(em:any):Observable<RegisterService>
  {
    return this.http.get<RegisterService>(serverurl+"/register/"+em)
  }

}


