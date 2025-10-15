import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import serverurl from './serverurl';
import { Observable } from 'rxjs';
@Injectable({
  providedIn: 'root'
})
export class PersonalinformationService {

  constructor(private http:HttpClient) { }

  getalluser():Observable<PersonalinformationService[]>
  {
    return this.http.get<PersonalinformationService[]>(serverurl+"/personalinformation")
  }
  addem(ad:PersonalinformationService):Observable<PersonalinformationService>
  {
    return this.http.post<PersonalinformationService>(serverurl+"/personalinformation",ad)
  }
  del(id:any):Observable<any>
  {
    return this.http.delete(serverurl+"/personalinformation/"+id)
  }
  update(id:any,ad:PersonalinformationService):Observable<PersonalinformationService>
  {
    return this.http.put<PersonalinformationService>(serverurl+"/personalinformation/"+id,ad)
  }
  search(id:any):Observable<PersonalinformationService>
  {
    return this.http.get<PersonalinformationService>(serverurl+"/personalinformation/"+id)
  }
  login(em:any,ps:any):Observable<PersonalinformationService[]>
  {
    return this.http.get<PersonalinformationService[]>(serverurl+"/personalinformation/"+em+"/"+ps)
  }


}
